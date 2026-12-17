# stage-transport-request-visibility-dev-r2-run-readback

```json
{
  "endpoint": "http://localhost:18100",
  "run": {
    "id": 402,
    "name": "AUTO Видимість логістичних селекторів — transport-request-visibility-dev-r2",
    "status": "COMPLETED",
    "environment": "dev",
    "version": null,
    "assignee": "autotest",
    "testPlanId": 73,
    "testPlanName": "AUTO TP REQ-LOG-TR",
    "startedAt": "2026-12-17T13:57:32.286434",
    "completedAt": "2026-12-17T13:57:33.046011",
    "createdAt": "2026-12-17T13:57:32.287937",
    "items": [
      {
        "id": 18565,
        "testId": "TC-TR-VIS-API-001",
        "title": "дерево містить власну й відкриту локації, не містить контрольну приховану.",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting\n  [8148L,\n    8919L,\n    8927L,\n    9206L,\n    10717L,\n    11109L,\n    11778L,\n    12143L,\n    12146L,\n    12149L,\n    12152L,\n    12155L,\n    12160L,\n    12164L,\n    12167L,\n    12170L,\n    12173L,\n    12177L,\n    12180L,\n    12543L,\n    13028L,\n    13529L,\n    13525L,\n    13483L,\n    13004L,\n    13003L,\n    13526L,\n    13041L,\n    13536L,\n    12259L,\n    12260L,\n    13317L,\n    13320L,\n    13318L,\n    13321L,\n    13322L,\n    12849L,\n    12852L,\n    12850L,\n    12853L,\n    12854L,\n    13326L,\n    13329L,\n    13327L,\n    13330L,\n    13331L,\n    13333L,\n    13336L,\n    13334L,\n    13337L,\n    13338L,\n    12843L,\n    12846L,\n    12844L,\n    12847L,\n    12848L,\n    13323L,\n    13324L,\n    13325L,\n    12857L,\n    13032L,\n    13034L,\n    13527L,\n    12046L,\n    12061L,\n    12049L,\n    12062L,\n    13229L,\n    13234L,\n    13961L,\n    14733L,\n    14756L,\n    12212L,\n    12144L,\n    12147L,\n    12150L,\n    12153L,\n    12156L,\n    12161L,\n    12165L,\n    12168L,\n    12171L,\n    12174L,\n    12178L,\n    12181L,\n    12224L,\n    12226L,\n    12228L,\n    12230L,\n    12232L,\n    12347L,\n    12350L,\n    12353L,\n    12356L,\n    12383L,\n    12217L,\n    12219L,\n    12185L,\n    12187L,\n    12189L,\n    12191L,\n    12193L,\n    12195L,\n    12197L,\n    12199L,\n    12202L,\n    12204L,\n    12206L,\n    12559L,\n    11671L,\n    11683L,\n    12374L,\n    12371L,\n    12359L,\n    12368L,\n    12380L,\n    12377L,\n    12365L,\n    11669L,\n    11675L,\n    11678L,\n    11681L,\n    11688L,\n    13150L,\n    11657L,\n    11661L,\n    15066L,\n    15142L,\n    14128L,\n    3215L,\n    1L,\n    150L,\n    149L,\n    63L,\n    311L,\n    13L,\n    468L,\n    24L,\n    45L,\n    184L,\n    18L,\n    14L,\n    164L,\n    3078L,\n    2607L,\n    2160L,\n    2172L,\n    147L,\n    13773L,\n    13774L,\n    145L,\n    16L,\n    154L,\n    163L,\n    3079L,\n    378L,\n    254L,\n    183L,\n    153L,\n    25L,\n    12L,\n    175L,\n    151L,\n    3064L,\n    51L,\n    50L,\n    166L,\n    248L,\n    177L,\n    10L,\n    377L,\n    32L,\n    16720L,\n    33L,\n    15L,\n    31L,\n    30L,\n    14895L,\n    23L,\n    14064L,\n    15061L,\n    2518L,\n    2806L,\n    2182L,\n    2100L,\n    2829L,\n    2437L,\n    3192L,\n    444L,\n    2366L,\n    2543L,\n    457L,\n    2422L,\n    158L,\n    159L,\n    4274L,\n    77L,\n    2089L,\n    2090L,\n    2519L,\n    2131L,\n    2132L,\n    2133L,\n    2130L,\n    12201L,\n    2087L,\n    53L,\n    2330L,\n    2328L,\n    65L,\n    2088L,\n    477L,\n    476L,\n    70L,\n    3234L,\n    2308L,\n    3155L,\n    2307L,\n    2309L,\n    66L,\n    2150L,\n    3065L,\n    74L,\n    2432L,\n    2433L,\n    2190L,\n    2189L,\n    64L,\n    2500L,\n    2497L,\n    148L,\n    160L,\n    4480L,\n    4481L,\n    4482L,\n    3199L,\n    138L,\n    161L,\n    162L,\n    2576L,\n    85L,\n    68L,\n    69L,\n    76L,\n    81L,\n    94L,\n    124L,\n    80L,\n    40L,\n    29L,\n    144L,\n    12819L,\n    12821L,\n    75L,\n    61L,\n    2360L,\n    314L,\n    79L,\n    132L,\n    55L,\n    255L,\n    443L,\n    283L,\n    96L,\n    187L,\n    91L,\n    211L,\n    99L,\n    250L,\n    143L,\n    194L,\n    122L,\n    207L,\n    125L,\n    203L,\n    220L,\n    241L,\n    282L,\n    281L,\n    276L,\n    251L,\n    231L,\n    189L,\n    198L,\n    300L,\n    253L,\n    86L,\n    263L,\n    84L,\n    196L,\n    227L,\n    267L,\n    240L,\n    256L,\n    274L,\n    238L,\n    133L,\n    219L,\n    221L,\n    204L,\n    277L,\n    288L,\n    82L,\n    257L,\n    101L,\n    100L,\n    289L,\n    44L,\n    230L,\n    265L,\n    280L,\n    239L,\n    103L,\n    286L,\n    246L,\n    190L,\n    210L,\n    293L,\n    242L,\n    206L,\n    244L,\n    89L,\n    258L,\n    121L,\n    141L,\n    279L,\n    192L,\n    93L,\n    215L,\n    191L,\n    208L,\n    212L,\n    232L,\n    135L,\n    271L,\n    71L,\n    127L,\n    247L,\n    92L,\n    126L,\n    243L,\n    197L,\n    290L,\n    284L,\n    259L,\n    119L,\n    237L,\n    130L,\n    199L,\n    193L,\n    98L,\n    123L,\n    202L,\n    58L,\n    234L,\n    188L,\n    72L,\n    57L,\n    224L,\n    186L,\n    112L,\n    302L,\n    249L,\n    209L,\n    214L,\n    217L,\n    117L,\n    87L,\n    205L,\n    46L,\n    226L,\n    252L,\n    52L,\n    292L,\n    223L,\n    95L,\n    110L,\n    218L,\n    287L,\n    106L,\n    228L,\n    200L,\n    222L,\n    291L,\n    97L,\n    136L,\n    236L,\n    273L,\n    213L,\n    245L,\n    108L,\n    233L,\n    41L,\n    363L,\n    216L,\n    16661L,\n    16662L,\n    16663L,\n    16664L,\n    229L,\n    201L,\n    14065L,\n    2414L,\n    11835L,\n    12574L,\n    12573L,\n    13154L,\n    13153L,\n    12560L,\n    11429L,\n    11672L,\n    11673L,\n    11684L,\n    11685L,\n    13768L,\n    13769L,\n    18636L,\n    18635L,\n    18631L,\n    18633L,\n    18632L,\n    18634L,\n    294L,\n    146L,\n    27L,\n    379L,\n    387L,\n    104L,\n    2489L,\n    2488L,\n    429L,\n    428L,\n    2850L,\n    54L,\n    474L,\n    49L,\n    37L,\n    59L,\n    467L,\n    2487L,\n    47L,\n    48L,\n    62L,\n    2466L,\n    111L,\n    137L,\n    38L,\n    139L,\n    2811L,\n    3089L,\n    362L,\n    115L,\n    134L,\n    176L,\n    355L,\n    303L,\n    116L,\n    22L,\n    2534L,\n    8L,\n    78L,\n    301L,\n    298L,\n    349L,\n    131L,\n    102L,\n    417L,\n    2374L,\n    34L,\n    21L,\n    114L,\n    26L,\n    398L,\n    2314L,\n    171L,\n    2579L,\n    2755L,\n    113L,\n    297L,\n    296L,\n    225L,\n    83L,\n    2840L,\n    170L,\n    2451L,\n    7L,\n    20L,\n    2144L,\n    317L,\n    408L,\n    473L,\n    2580L,\n    2559L,\n    418L,\n    2443L,\n    2528L,\n    385L,\n    455L,\n    319L,\n    4L,\n    438L,\n    73L,\n    235L,\n    56L,\n    185L,\n    422L,\n    2552L,\n    118L,\n    195L,\n    128L,\n    2893L,\n    2499L,\n    376L,\n    383L,\n    434L,\n    2162L,\n    2544L,\n    3200L,\n    405L,\n    3202L,\n    3131L,\n    167L,\n    403L,\n    380L,\n    2503L,\n    388L,\n    2426L,\n    2352L,\n    2351L,\n    466L,\n    3133L,\n    2086L,\n    2363L,\n    2565L,\n    2866L,\n    2838L,\n    381L,\n    2498L,\n    2561L,\n    445L,\n    420L,\n    459L,\n    2455L,\n    442L,\n    3115L,\n    404L,\n    3090L,\n    2906L,\n    2434L,\n    3075L,\n    2535L,\n    462L,\n    436L,\n    2817L,\n    449L,\n    3201L,\n    3071L,\n    2298L,\n    2815L,\n    2799L,\n    2832L,\n    3087L,\n    2181L,\n    364L,\n    3074L,\n    2553L,\n    401L,\n    3150L,\n    351L,\n    416L,\n    2761L,\n    2577L,\n    3148L,\n    2424L,\n    308L,\n    3098L,\n    450L,\n    456L,\n    2436L,\n    2889L,\n    2562L,\n    461L,\n    386L,\n    369L,\n    2828L,\n    2161L,\n    3147L,\n    2481L,\n    2282L,\n    361L,\n    2853L,\n    2852L,\n    36L,\n    2395L,\n    2568L,\n    345L,\n    2505L,\n    3104L,\n    2908L,\n    42L,\n    358L,\n    2504L,\n    321L,\n    313L,\n    2849L,\n    312L,\n    172L,\n    174L,\n    181L,\n    327L,\n    328L,\n    168L,\n    333L,\n    357L,\n    260L,\n    264L,\n    278L,\n    262L,\n    270L,\n    272L,\n    275L,\n    269L,\n    261L,\n    268L,\n    266L,\n    285L,\n    18607L,\n    18606L,\n    463L,\n    323L,\n    3227L,\n    2380L,\n    14063L,\n    2808L,\n    2791L,\n    390L,\n    178L,\n    392L,\n    329L,\n    2566L,\n    2520L,\n    2558L,\n    2140L,\n    347L,\n    3149L,\n    2560L,\n    169L,\n    375L,\n    2444L,\n    425L,\n    471L,\n    440L,\n    3053L,\n    2843L,\n    335L,\n    2892L,\n    395L,\n    406L,\n    2772L,\n    2824L,\n    2134L,\n    2888L,\n    3186L,\n    2885L,\n    396L,\n    2763L,\n    2142L,\n    397L,\n    421L,\n    342L,\n    454L,\n    2430L,\n    344L,\n    338L,\n    2868L,\n    2361L,\n    2550L,\n    346L,\n    413L,\n    2547L,\n    430L,\n    332L,\n    3132L,\n    353L,\n    2334L,\n    2141L,\n    409L,\n    324L,\n    348L,\n    366L,\n    2542L,\n    389L,\n    2350L,\n    2823L,\n    410L,\n    437L,\n    426L,\n    309L,\n    2886L,\n    2421L,\n    179L,\n    2382L,\n    2155L,\n    2411L,\n    2101L,\n    2378L,\n    2285L,\n    2139L,\n    2183L,\n    3228L,\n    3119L,\n    2855L,\n    368L,\n    310L,\n    374L,\n    2415L,\n    1278L,\n    352L,\n    435L,\n    2907L,\n    180L,\n    371L,\n    393L,\n    2511L,\n    3054L,\n    458L,\n    2797L,\n    316L,\n    2762L,\n    2582L,\n    12163L,\n    2446L,\n    427L,\n    336L,\n    350L,\n    2901L,\n    3105L,\n    446L,\n    2286L,\n    3171L,\n    3154L,\n    2858L,\n    318L,\n    2096L,\n    453L,\n    384L,\n    441L,\n    2860L,\n    3146L,\n    2854L,\n    373L,\n    432L,\n    394L,\n    439L,\n    2869L,\n    165L,\n    464L,\n    3077L,\n    325L,\n    391L,\n    2359L,\n    339L,\n    2510L,\n    448L,\n    372L,\n    2355L,\n    3088L,\n    360L,\n    3203L,\n    2482L,\n    28L,\n    415L,\n    3156L,\n    2266L,\n    2484L,\n    2485L,\n    478L,\n    370L,\n    182L,\n    2295L,\n    2429L,\n    2827L,\n    2399L,\n    3134L,\n    11L,\n    3157L,\n    2435L,\n    2873L,\n    2171L,\n    460L,\n    2381L,\n    451L,\n    3193L,\n    3052L,\n    399L,\n    382L,\n    475L,\n    19L,\n    2379L,\n    322L,\n    2416L,\n    2445L,\n    447L,\n    356L,\n    470L,\n    433L,\n    469L,\n    2486L,\n    354L,\n    2902L,\n    419L,\n    9L,\n    2284L,\n    452L,\n    2310L,\n    331L,\n    400L,\n    3072L,\n    340L,\n    337L,\n    472L,\n    424L,\n    2267L,\n    2373L,\n    365L,\n    2825L,\n    2092L,\n    330L,\n    2091L,\n    2154L,\n    326L,\n    2567L,\n    3163L,\n    6L,\n    402L,\n    2304L,\n    2335L,\n    334L,\n    2396L,\n    359L,\n    320L,\n    414L,\n    2333L,\n    367L,\n    2909L,\n    412L,\n    2581L,\n    3164L,\n    411L,\n    465L,\n    407L,\n    3204L,\n    2867L,\n    3073L,\n    90L,\n    67L,\n    2851L,\n    88L,\n    129L,\n    315L,\n    2538L,\n    343L,\n    2372L,\n    13079L]\nnot to contain\n  [18635L, 18636L]\nbut found\n  [18635L, 18636L]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-001",
        "executedAt": "2026-12-17T15:53:02"
      },
      {
        "id": 18566,
        "testId": "TC-TR-VIS-API-002",
        "title": "пошук за маркером і точною назвою не розкриває приховану локацію.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting\n  [18636L, 18633L, 18635L, 18632L, 18631L, 18634L]\nnot to contain\n  [18635L, 18636L]\nbut found\n  [18635L, 18636L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:30)\n-- failure 2 --\nExpecting empty but was: [18635L]\nat TransportRequestVisibilityApiTest.locationSearchHonorsRegions(TransportRequestVisibilityApiTest.java:32)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-002",
        "executedAt": "2026-12-17T15:53:01"
      },
      {
        "id": 18567,
        "testId": "TC-TR-VIS-API-003",
        "title": "дозволений ресурс присутній, прихований відсутній у пошуку й усіх сторінках контрольної вибірки.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (3 failures)\n-- failure 1 --\nExpecting\n  [18718L, 18720L, 18719L]\nnot to contain\n  [18720L]\nbut found\n  [18720L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:39)\n-- failure 2 --\nExpecting\n  [18718L, 18720L, 18719L]\nnot to contain\n  [18720L]\nbut found\n  [18720L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:42)\n-- failure 3 --\nExpecting empty but was: [18720L]\nat TransportRequestVisibilityApiTest.cargoSearchAndPaginationHonorResourceRegions(TransportRequestVisibilityApiTest.java:43)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-003",
        "executedAt": "2026-12-17T15:52:45"
      },
      {
        "id": 18568,
        "testId": "TC-TR-VIS-API-004",
        "title": "без storageId немає переходу до глобального довідника прихованих ресурсів.",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting\n  [18718L, 18720L, 18719L]\nnot to contain\n  [18720L]\nbut found\n  [18720L]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-004",
        "executedAt": "2026-12-17T15:52:50"
      },
      {
        "id": 18569,
        "testId": "TC-TR-VIS-API-005",
        "title": "storageId сторонньої локації не розкриває її залишків через логістичний API.",
        "status": "FAIL",
        "actualResult": "\n              \nExpecting\n  [18720L]\nnot to contain\n  [18720L]\nbut found\n  [18720L]\n\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-005",
        "executedAt": "2026-12-17T15:53:00"
      },
      {
        "id": 18570,
        "testId": "TC-TR-VIS-API-006",
        "title": "arrange→видалити ресурс з області→повторити той самий GET; відкликаний ресурс зникає, незалежний дозволений залишається.",
        "status": "FAIL",
        "actualResult": "\n              \nMultiple Failures (2 failures)\n-- failure 1 --\nExpecting empty but was: [18719L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:66)\n-- failure 2 --\nExpecting\n  [18718L, 18720L, 18719L]\nnot to contain\n  [18719L, 18720L]\nbut found\n  [18719L, 18720L]\nat TransportRequestVisibilityApiTest.revokedResourceDisappearsOnRepeatedSearch(TransportRequestVisibilityApiTest.java:67)\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-006",
        "executedAt": "2026-12-17T15:53:03"
      },
      {
        "id": 18571,
        "testId": "TC-TR-VIS-API-008",
        "title": "власник FULL_ACCESS та ADMIN зберігають доступ до всіх контрольних придатних локацій і ресурсів.",
        "status": "PASS",
        "actualResult": null,
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-API-008",
        "executedAt": "2026-12-17T15:52:57"
      },
      {
        "id": 18572,
        "testId": "TC-TR-VIS-UI-001",
        "title": "реальний вибір відкритої локації в «Звідки» та пошук прихованої без можливості вибору.",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-place-from-option-18641\\\"]\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-001",
        "executedAt": "2026-12-17T15:55:10"
      },
      {
        "id": 18573,
        "testId": "TC-TR-VIS-UI-002",
        "title": "та сама перевірка для «Куди».",
        "status": "FAIL",
        "actualResult": "\n              Locator expected to have count: 0\nReceived: 1\n\nCall log:\n  - Locator.expect with timeout 5000ms\n  - waiting for locator(\"internal:attr=[data-testid=\\\"logistics-place-to-option-18641\\\"]\")\n    9 × locator resolved to 1 element\n      - unexpected value \"1\"\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-002",
        "executedAt": "2026-12-17T15:55:18"
      },
      {
        "id": 18574,
        "testId": "TC-TR-VIS-UI-003",
        "title": "«Що веземо» дає вибрати дозволений ресурс, але не показує прихований за точною назвою.",
        "status": "FAIL",
        "actualResult": "TEST ERROR: location popover focus restoration cancelled cargo lookup; helper corrected and these cases rerun separately. \n              Timeout 30000ms exceeded\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-003",
        "executedAt": "2026-12-17T15:54:00"
      },
      {
        "id": 18575,
        "testId": "TC-TR-VIS-UI-004",
        "title": "ресурс спочатку доступний; після відкликання, reload і повторного пошуку відсутній; контрольний дозволений ресурс доступний.",
        "status": "FAIL",
        "actualResult": "TEST ERROR: location popover focus restoration cancelled cargo lookup; helper corrected and these cases rerun separately. \n              Timeout 30000ms exceeded\n            ",
        "comment": null,
        "defectId": null,
        "automationTestId": "TC-TR-VIS-UI-004",
        "executedAt": "2026-12-17T15:54:35"
      }
    ]
  },
  "importResponse": {
    "runId": 402,
    "matched": 11,
    "created": 11,
    "updated": 0,
    "skippedManual": 0,
    "skippedOutOfScope": 0,
    "unmatched": [],
    "outOfScope": []
  },
  "caseStatuses": [
    {
      "testId": "TC-TR-VIS-API-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-008",
      "executionStatus": "PASS"
    },
    {
      "testId": "TC-TR-VIS-API-005",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-002",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-API-006",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-003",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-004",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-001",
      "executionStatus": "FAIL"
    },
    {
      "testId": "TC-TR-VIS-UI-002",
      "executionStatus": "FAIL"
    }
  ],
  "verified": true
}
```
