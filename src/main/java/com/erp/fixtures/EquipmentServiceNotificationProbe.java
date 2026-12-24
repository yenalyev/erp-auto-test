package com.erp.fixtures;

import com.erp.api.clients.ApiExecutor;
import com.erp.api.endpoints.ApiEndpointDefinition;
import com.erp.enums.UserRole;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import java.util.*;
import java.util.regex.Pattern;
import static org.assertj.core.api.Assertions.assertThat;

/** The browser endpoint is a destructive pull: retain every observed item instead of re-reading it. */
public class EquipmentServiceNotificationProbe {
    private final ApiExecutor api;
    private final List<UserRole> roles;
    public EquipmentServiceNotificationProbe(ApiExecutor api,UserRole... roles){this.api=api;this.roles=List.of(roles);}
    @Step("Observe real browser notification deliveries: {event}")
    public Map<UserRole,List<Map<String,Object>>> observe(String event,int seconds){
        Map<UserRole,Map<String,Map<String,Object>>> collected=new LinkedHashMap<>();
        roles.forEach(r->collected.put(r,new LinkedHashMap<>()));
        long until=System.nanoTime()+java.util.concurrent.TimeUnit.SECONDS.toNanos(seconds);
        do {
            for(var role:roles){
                var r=api.execute(ApiEndpointDefinition.NOTIFICATION_BROWSER_GET,role);
                assertThat(r.statusCode()).as(r.asString()).isEqualTo(200);
                for(Map<String,Object> n:r.jsonPath().<Map<String,Object>>getList("$"))collected.get(role).put(String.valueOf(n.get("id")),n);
            }
            if(System.nanoTime()<until)try{Thread.sleep(250);}catch(InterruptedException e){Thread.currentThread().interrupt();throw new RuntimeException(e);}
        }while(System.nanoTime()<until);
        Map<UserRole,List<Map<String,Object>>> result=new LinkedHashMap<>();
        collected.forEach((role,items)->result.put(role,new ArrayList<>(items.values())));
        try{Allure.addAttachment("Notification observation — "+event,"application/json",new ObjectMapper().writeValueAsString(result),".json");}
        catch(com.fasterxml.jackson.core.JsonProcessingException e){throw new RuntimeException(e);}
        return result;
    }
    public static List<Map<String,Object>> matching(Map<UserRole,List<Map<String,Object>>> observed,UserRole role,long request,String text){
        Pattern id=Pattern.compile("(?:№\\s*|request=)"+request+"(?:\\D|$)");
        return observed.get(role).stream().filter(n->{
            var params=n.get("params") instanceof Map<?,?> m?m:Map.of();
            String rendered=String.valueOf(n.get("title"))+" "+n.get("description")+" "+n.get("link");
            return (String.valueOf(params.get("request_id")).equals(String.valueOf(request))||id.matcher(rendered).find())&&rendered.contains(text);
        }).toList();
    }
    public static void delivery(SoftAssertions softly,Map<UserRole,List<Map<String,Object>>> observed,UserRole role,long request,String text,boolean expected){
        var delivered=matching(observed,role,request,"");
        softly.assertThat(delivered).as("Доставка request=%s, role=%s",request,role).hasSize(expected?1:0);
        if(expected&&!delivered.isEmpty()&&!text.isBlank()){
            softly.assertThat(matching(observed,role,request,text))
                    .as("Текст доставленого сповіщення request=%s, role=%s, очікує=%s",request,role,text).hasSize(1);
        }
    }
}
