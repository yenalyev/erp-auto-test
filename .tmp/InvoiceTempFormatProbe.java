import java.nio.file.*;
import org.jodconverter.local.LocalConverter;
import org.jodconverter.core.office.OfficeManager;
import org.jodconverter.core.task.OfficeTask;
public class InvoiceTempFormatProbe {
 public static void main(String[] args) throws Exception {
  OfficeManager manager = new OfficeManager(){
   public void execute(OfficeTask t){System.out.println("OFFICE_TASK_REACHED");}
   public boolean isRunning(){return true;}
   public void start(){} public void stop(){}
  };
  var converter=LocalConverter.make(manager);
  for(boolean dotted:new boolean[]{false,true}) {
   var src=Files.createTempFile(Path.of(".tmp"),"7212",dotted?".docx":"docx");
   var dst=Files.createTempFile(Path.of(".tmp"),"7212",dotted?".pdf":"pdf");
   try {
    System.out.println("SUFFIX "+(dotted?"WITH_DOT":"WITHOUT_DOT"));
    converter.convert(src.toFile()).to(dst.toFile()).execute();
    System.out.println("FORMAT_ACCEPTED");
   }catch(Exception e){e.printStackTrace(System.out);}
   finally {Files.delete(src);Files.delete(dst);}
  }
 }
}
