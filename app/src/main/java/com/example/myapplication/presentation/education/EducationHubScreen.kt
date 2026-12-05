package com.example.myapplication.presentation.education

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.presentation.components.LungCareCard
import com.example.myapplication.presentation.components.LungCareTag
import com.example.myapplication.presentation.home.homePalette

data class ArticleItem(
    val id: String,
    val title: String,
    val summary: String,
    val readTime: String,
    val category: String,
    val body: String
)

private fun articles(ar: Boolean): List<ArticleItem> = if (ar) listOf(
    ArticleItem("1", "فهم الأشعة المقطعية منخفضة الجرعة (LDCT)", "إزاي الأشعة دي بتكشف عقد الرئة بدري قبل ما الأعراض تظهر.", "4 دقايق", "الفحص",
        "الأشعة المقطعية منخفضة الجرعة بتصوّر الرئة بجرعة إشعاع أقل من الأشعة المقطعية العادية. الغرض منها اكتشاف عقد صغيرة في الرئة بدري عند ناس معرضين لخطر أعلى ولسه معندهمش أعراض.\n\nمين بيتوصى له بيها عادة؟ الإرشادات الشائعة (زي USPSTF) بتقول: عمر 50 إلى 80 سنة، ودخّن 20 باكو/سنة أو أكتر (علبة يوميًا لمدة 20 سنة مثلًا)، ومدخن حاليًا أو بطّل من أقل من 15 سنة.\n\nإيه اللي ممكن يحصل؟ كتير من العقد بتطلع حميدة. الدكتور ممكن يطلب أشعة متابعة بعد شهور بدل ما يعمل حاجة فورًا. ساعات بيطلع نتايج غلط (إيجابية كاذبة) محتاجة فحوصات إضافية.\n\nأهم نقطة: القرار بتاخده مع دكتورك. التطبيق هنا للتوعية فقط ومش بيشخّص."),
    ArticleItem("2", "التعرف على أعراض التنفس المستمرة", "الفرق بين الكحة الموسمية العادية والأعراض اللي محتاجة كشف.", "5 دقايق", "الأعراض",
        "كلّم دكتور لو الأعراض دي استمرت أو اتكررت:\n• كحة أكتر من 3 أسابيع\n• كحة بدم أو بلغم فيه دم\n• ضيق نفس جديد أو بيزيد\n• ألم في الصدر مع التنفس أو الكحة\n• بحة صوت مستمرة\n• نزول وزن بدون سبب أو إرهاق شديد\n• التهابات صدر بتتكرر\n\nروح الطوارئ فورًا لو في كحة بدم كتير، أو ضيق نفس شديد، أو ألم صدر قوي مفاجئ.\n\nمعظم الأعراض دي ليها أسباب تانية أبسط، لكن الأحسن تتفحص. سجّل أعراضك في التطبيق وخدها معاك للدكتور."),
    ArticleItem("3", "التحضير لزيارة دكتور الصدر", "قايمة بالأوراق والأشعة والأسئلة اللي تجيبها معاك.", "3 دقايق", "دليل الرعاية",
        "قبل الزيارة جهّز:\n• كل الأشعة والتحاليل السابقة (الأفلام والتقارير)\n• قايمة الأدوية اللي بتاخدها حاليًا بالجرعات\n• تاريخ التدخين بالتقريب (كام علبة في اليوم وكام سنة)\n• التاريخ العائلي لأمراض الرئة أو السرطان\n• الأعراض ومتى بدأت وإيه اللي بيزودها\n• أسئلتك (استخدم شاشة أسئلة الدكتور في التطبيق)\n\nخد معاك حد من العيلة لو تقدر، وسجّل اللي الدكتور يقوله."),
    ArticleItem("4", "الإقلاع عن التدخين", "أهم خطوة لصحة الرئة، وفي مساعدة متاحة.", "4 دقايق", "الوقاية",
        "الإقلاع عن التدخين بيقلل خطر سرطان الرئة وأمراض الصدر في أي سن، وكل سنة بدون تدخين بتفرق.\n\nحاجات بتساعد:\n• حدد يوم للإقلاع وقول لأهلك وأصحابك\n• اسأل دكتورك عن بدائل النيكوتين أو أدوية مساعدة\n• تجنب المواقف اللي بتحفزك على التدخين\n• لو رجعت تدخن مرة، ده مش فشل، كمّل من تاني\n\nاتكلم مع دكتورك أو صيدلي عن أنسب خطة ليك."),
    ArticleItem("5", "يعني إيه عقدة في الرئة؟", "معظم العقد حميدة، وده اللي بيحصل بعد ما تتلاقى.", "3 دقايق", "الفحص",
        "العقدة الرئوية بقعة صغيرة (أقل من 3 سم) بتظهر في أشعة الصدر. غالبًا بتكون ندبة قديمة أو التهاب سابق أو نسيج حميد.\n\nالدكتور بيبص على الحجم والشكل والتغير مع الوقت. العقد الصغيرة غالبًا بتتابع بأشعة بعد شهور. العقد الأكبر أو المشكوك فيها ممكن تحتاج أشعة PET أو خزعة.\n\nماتقلقش من مجرد وجود عقدة، وماتأجلش المتابعة اللي الدكتور طلبها."),
    ArticleItem("6", "أساسيات صحة الرئة اليومية", "خمس عادات صغيرة بتفرق في صحة رئتك على المدى الطويل.", "4 دقايق", "الوقاية",
        "صحة الرئة مش بس عن التدخين. الحاجات دي بتفرق:\n• بلاش تدخين ولا تدخين سلبي، ولو بتدخن فالإقلاع في أي سن بيفرق\n• هوّي البيت والشغل، وافتح الشبابيك يوميًا\n• اشرب مياه كفاية، وحرّك جسمك بانتظام\n• خد التطعيمات اللي دكتورك يوصي بيها\n• لو عندك كحة أو ضيق نفس مستمر، افحص بدل ما تستنى\n\nمفيش حاجة هنا بتشخّص، لكن العادات دي بتقلل التعرض للمهيجات وبتخلي أي مشكلة تتلاقى بدري."),
    ArticleItem("7", "الغبار وجودة الهوا والكمامة", "إمتى تلبس ماسك، وإزاي تقلل تعرضك للغبار والدخان.", "4 دقايق", "الوقاية",
        "الهوا الملوث والغبار ودخان الشوي أو البخور كلهم مهيجات للرئة، وبيزودوا الكحة وضيق النفس عند الناس الحساسة.\n\nحاجات عملية:\n• في أيام العواصف الترابية قلل الخروج، واقفل الشبابيك\n• لو لازم تخرج، كمامة محكمة على الوش (زي N95) بتقلل الغبار اللي بيوصل للرئة\n• في البيت: تهوية يومية، وبلاش تدخين جوه البيت نهائي\n• لو بتستخدم منظفات أو دهانات، هوّي المكان واتبع التعليمات على العلبة\n\nلو عندك ضيق نفس متزايد مع الغبار، كلّم دكتورك. الكمامة بتقلل التعرض ومش علاج."),
    ArticleItem("8", "تمارين تنفس بسيطة", "تمرينين تقدر تعملهم في البيت لتحسين إحساسك بالتنفس.", "3 دقايق", "دليل الرعاية",
        "تمارين التنفس بتساعد على تهدئة النفس وتقوية عضلات التنفس، ومش بديل عن علاج. جرّب:\n\n1) التنفس البطني: اقعد مرتاح، حط إيدك على بطنك، خد نفس من الأنف وخلي بطنك تطلع، وبعدين زفير بطيء من الفم. كرر 5 إلى 10 مرات.\n2) التنفس بشفايف مضمومة: خد نفس من الأنف ببطء، وبعدين زفير من الفم وشفايفك مضمومة كأنك بتصفّر. ده بيساعد لو حسيت بضيق نفس بسيط.\n\nقف لو حسيت بدوخة أو تعب. ولو ضيق النفس شديد أو جديد، ده مش وقت تمرين، ده وقت دكتور أو طوارئ."),
    ArticleItem("9", "البخاخات وأدوية الاستنشاق: أساسيات", "إزاي تستخدم البخاخ صح وإيه اللي يخلي الدوا ميوصلكش.", "4 دقايق", "دليل الرعاية",
        "كتير من أدوية الرئة بتتاخد بالاستنشاق، والطريقة الصح بتفرق في النتيجة:\n• رجّ البخاخ لو مكتوب على العلبة، واقرا التعليمات المرفقة\n• خد نفس عميق وبطيء مع الضغط، وبعدين استنى ثواني قبل النفس التاني\n• لو بتستخدم كورتيزون بالاستنشاق، اغسل بقك بعدها\n• استخدم سبيسر لو دكتورك وصفه، بيساعد الدوا يوصل أحسن\n• نضّف البخاخ بانتظام\n\nمهم: التطبيق مش بيقول جرعات. متغيّرش جرعة ولا توقف دوا من نفسك، وكلّم دكتورك أو الصيدلي لو حاسس إن الدوا مش بيفرق."),
    ArticleItem("10", "إمتى تتصل بالطوارئ فورًا", "علامات لازم تتصرف معاها على طول مش تستنى.", "3 دقايق", "الأعراض",
        "روح الطوارئ أو اتصل بالإسعاف (123 في مصر) فورًا لو حصل:\n• كحة بدم بكمية واضحة أو مستمرة\n• ضيق نفس شديد أو مش قادر تتكلم بجملة كاملة\n• ألم صدر قوي مفاجئ، أو ضربات قلب سريعة مع دوخة\n• شفايف أو أطراف بتبقى زرقاء\n• تشنجات أو فقدان وعي\n\nلو الأعراض أقل شدة لكن مستمرة أكتر من تلات أسابيع، أو بتزيد، اعملك موعد مع دكتور. التطبيق بيسجل الأعراض وبيطلع تنبيه للعلامات الخطيرة، لكنه مش بديل عن الطوارئ."),
    ArticleItem("11", "تطعيمات الأنفلونزا والالتهاب الرئوي", "التطعيمات بتقلل مضاعفات التهابات الصدر، خصوصًا لمرضى الرئة.", "3 دقايق", "الوقاية",
        "التهابات الصدر الفيروسية والبكتيرية بتزيد تعب مرضى الرئة، والتطعيمات بتقلل احتمال المضاعفات.\n\nبشكل عام:\n• تطعيم الأنفلونزا بيتاخد سنويًا، وأفضل وقت قبل بداية الشتا\n• تطعيم الالتهاب الرئوي (البكتيري) بيتوصى بيه لناس معينة حسب السن والأمراض المزمنة\n• التطعيم مش بيمنع كل الالتهابات، لكنه بيقلل الشدة\n\nاللي يحدد التطعيمات المناسبة ليك هو دكتورك حسب سنك وتاريخك المرضي. اسأله في زيارتك الجاية."),
    ArticleItem("12", "التغذية والحركة لصحة الرئة", "الوزن والأكل والحركة بيساعدوا جسمك يتنفس أحسن.", "4 دقايق", "الوقاية",
        "مفيش أكل بيعالج الرئة، لكن التغذية والحركة بيساندوا التنفس:\n• وجبات متوازنة فيها بروتين وخضار وفواكه، ومياه كفاية\n• الوزن الزيادة بيصعّب التنفس، والنزول الزيادة بيضعف العضلات، فالمطلوب توازن\n• المشي 20 إلى 30 دقيقة معظم أيام الأسبوع لو دكتورك ما نصحش بغير كده\n• تمارين مقاومة بسيطة بتقوي العضلات، بما فيها عضلات التنفس\n• بلاش وجبات كبيرة قبل المجهود\n\nلو عندك مرض مزمن في الرئة أو القلب، اتكلم مع دكتورك قبل ما تبدأ أي برنامج رياضي."),
    ArticleItem("13", "إزاي تقرا تقرير أشعة أو مقطعية", "مصطلحات بتتكرر في التقارير وإيه معناها بشكل مبسط.", "5 دقايق", "الفحص",
        "في تقارير الأشعة والمقطعية هتلاقي كلمات زي:\n• Opacity أو Densities: مناطق أكتر بياضًا من الطبيعي، وليها أسباب كتير أشهرها التهاب أو ندبة\n• Nodule: عقدة صغيرة، غالبًا حميدة وبتتابع بأشعة\n• Consolidation: منطقة فيها سائل أو التهاب، شائعة في الالتهاب الرئوي\n• Atelectasis: انكماش جزء من الرئة، وبيرجع كتير بعد العمليات أو البلغم\n• Effusion: سائل حوالين الرئة\n• No acute findings: مفيش حاجة مستعجلة في الصورة\n\nالتقرير بيتقرا مع تاريخك وأعراضك، ومش بيتقرا لوحده. خد التقرير لدكتورك وما تبنيش قرار على كلمة واحدة فيه."),
) else listOf(
    ArticleItem("1", "Understanding Low-Dose CT (LDCT) Screening", "How LDCT scans find small lung nodules before symptoms appear.", "4 min read", "Screening",
        "A low-dose CT scan images your lungs with less radiation than a standard CT. Its goal is to find small lung nodules early in people at higher risk who have no symptoms.\n\nWho is usually advised to have it? Common guidelines (for example USPSTF) say: age 50 to 80, a smoking history of 20 pack-years or more (for example one pack a day for 20 years), and currently smoking or having quit within the last 15 years.\n\nWhat can happen? Many nodules turn out to be harmless. Your doctor may ask for a repeat scan after a few months instead of acting right away. Sometimes a scan gives a false alarm that needs more tests.\n\nThe key point: the decision is yours and your doctor's. This app is educational and does not diagnose."),
    ArticleItem("2", "Recognizing Persistent Respiratory Symptoms", "Telling a common seasonal cough from symptoms that need a check-up.", "5 min read", "Symptoms",
        "See a doctor if these last or keep coming back:\n• A cough for more than 3 weeks\n• Coughing up blood or blood-streaked mucus\n• New or worsening shortness of breath\n• Chest pain with breathing or coughing\n• Hoarseness that does not go away\n• Unexplained weight loss or heavy tiredness\n• Repeated chest infections\n\nGo to emergency care right away for heavy coughing of blood, severe shortness of breath, or sudden strong chest pain.\n\nMost of these symptoms have simpler causes, but it is best to get checked. Log your symptoms in the app and bring them to your visit."),
    ArticleItem("3", "Preparing for Your Pulmonology Consultation", "A checklist of records and questions to bring to your doctor.", "3 min read", "Care Guide",
        "Before the visit, gather:\n• Past scans and lab results (films and reports)\n• A list of your current medicines and doses\n• Your smoking history (packs per day and years)\n• Family history of lung disease or cancer\n• Your symptoms, when they started and what makes them worse\n• Your questions (use the Doctor Questions screen in the app)\n\nBring a family member if you can, and write down what the doctor says."),
    ArticleItem("4", "Quitting Smoking", "The best thing for your lungs, and help is available.", "4 min read", "Prevention",
        "Quitting lowers your risk of lung cancer and lung disease at any age, and every smoke-free year counts.\n\nWhat helps:\n• Pick a quit date and tell family and friends\n• Ask your doctor about nicotine replacement or medicines that help\n• Avoid situations that trigger you\n• If you slip once, it is not failure. Start again\n\nTalk to your doctor or pharmacist about the best plan for you."),
    ArticleItem("5", "What Is a Lung Nodule?", "Most nodules are harmless. Here is what happens after one is found.", "3 min read", "Screening",
        "A lung nodule is a small spot (under 3 cm) seen on a chest scan. Often it is an old scar, a past infection, or harmless tissue.\n\nYour doctor looks at size, shape and change over time. Small nodules are usually watched with a repeat scan after some months. Larger or suspicious ones may need a PET scan or a biopsy.\n\nHaving a nodule is not a reason to panic, and do not skip the follow-up your doctor asked for."),
    ArticleItem("6", "Everyday Lung Health Basics", "Five small habits that make a difference over time.", "4 min read", "Prevention",
        "Lung health is not only about smoking. These help:\n• Avoid smoking and second-hand smoke. Quitting helps at any age\n• Air out your home and workplace daily\n• Drink enough water and move regularly\n• Take the vaccines your doctor recommends\n• If a cough or breathlessness persists, get checked instead of waiting\n\nNothing here diagnoses anything, but these habits reduce exposure to irritants and help problems be found earlier."),
    ArticleItem("7", "Dust, Air Quality and Masks", "When a mask helps, and how to cut your exposure to dust and smoke.", "4 min read", "Prevention",
        "Polluted air, dust, incense and cooking smoke irritate the lungs and worsen cough and breathlessness in sensitive people.\n\nPractical steps:\n• On dusty days, limit going out and keep windows closed\n• If you must go out, a well-fitted mask (such as N95) reduces the dust that reaches your lungs\n• At home: ventilate daily, and never smoke indoors\n• With cleaners or paints, ventilate and follow the label instructions\n\nIf breathlessness increases with dust, talk to your doctor. A mask reduces exposure; it is not treatment."),
    ArticleItem("8", "Simple Breathing Exercises", "Two exercises you can do at home to feel more in control of your breathing.", "3 min read", "Care Guide",
        "Breathing exercises can help you feel calmer and train breathing muscles. They are not a substitute for treatment. Try:\n\n1) Belly breathing: sit comfortably, put a hand on your belly, breathe in through your nose letting the belly rise, then breathe out slowly through your mouth. Repeat 5 to 10 times.\n2) Pursed-lip breathing: breathe in slowly through your nose, then out through pursed lips as if whistling. This helps with mild breathlessness.\n\nStop if you feel dizzy or tired. Severe or new breathlessness is not a time to exercise; it is a time to call a doctor or emergency care."),
    ArticleItem("9", "Inhalers and Inhaled Medicines: Basics", "How to use an inhaler properly, and what stops the medicine reaching your lungs.", "4 min read", "Care Guide",
        "Many lung medicines are inhaled, and technique matters:\n• Shake the inhaler if the label says so, and read the leaflet\n• Breathe in slowly and deeply while pressing, then wait a few seconds before the next breath\n• If you use an inhaled steroid, rinse your mouth afterwards\n• Use a spacer if your doctor prescribed one; it helps the medicine reach the lungs\n• Clean the inhaler regularly\n\nImportant: the app does not give doses. Do not change a dose or stop a medicine on your own. Tell your doctor or pharmacist if it does not seem to help."),
    ArticleItem("10", "When to Call Emergency Services", "Signs to act on immediately, not later.", "3 min read", "Symptoms",
        "Go to emergency care or call your local emergency number (123 in Egypt) right away for:\n• Coughing up a clear amount of blood, or ongoing blood\n• Severe breathlessness, or being unable to speak a full sentence\n• Sudden strong chest pain, or a fast heartbeat with dizziness\n• Blue lips or fingertips\n• Seizures or loss of consciousness\n\nIf symptoms are milder but last more than three weeks or get worse, book a doctor visit. The app logs symptoms and flags red flags, but it does not replace emergency care."),
    ArticleItem("11", "Flu and Pneumonia Vaccines", "Vaccines reduce complications from chest infections, especially with lung disease.", "3 min read", "Prevention",
        "Viral and bacterial chest infections are harder on people with lung disease, and vaccines reduce the risk of complications.\n\nIn general:\n• The flu vaccine is given yearly, ideally before winter\n• The pneumococcal vaccine is recommended for certain people based on age and chronic conditions\n• Vaccines do not prevent every infection, but they reduce severity\n\nYour doctor decides which vaccines fit your age and history. Ask at your next visit."),
    ArticleItem("12", "Nutrition and Movement for Lung Health", "Weight, food and activity help your body breathe better.", "4 min read", "Prevention",
        "No food treats the lungs, but nutrition and movement support breathing:\n• Balanced meals with protein, vegetables and fruit, and enough water\n• Extra weight makes breathing harder, and being underweight weakens muscles, so balance matters\n• Walk 20 to 30 minutes most days if your doctor has not advised otherwise\n• Simple strength exercises build muscle, including breathing muscles\n• Avoid large meals right before activity\n\nIf you have chronic lung or heart disease, talk to your doctor before starting an exercise programme."),
    ArticleItem("13", "Reading an X-ray or CT Report", "Common report terms and what they mean in plain words.", "5 min read", "Screening",
        "In X-ray and CT reports you will see words such as:\n• Opacity or densities: areas whiter than normal, with many causes, most often infection or scarring\n• Nodule: a small spot, often harmless and usually watched with a repeat scan\n• Consolidation: an area with fluid or infection, common in pneumonia\n• Atelectasis: a collapsed part of the lung, often after surgery or from mucus\n• Effusion: fluid around the lung\n• No acute findings: nothing urgent seen on this image\n\nA report is read together with your history and symptoms, never alone. Bring it to your doctor and do not base a decision on one word."),
)

@Composable
fun EducationHubScreen(onBack: () -> Unit = {}) {
    val p = homePalette()
    val ar = LocalConfiguration.current.locales[0].language == "ar"
    val list = remember(ar) { articles(ar) }
    var openId by remember { mutableStateOf<String?>(null) }
    val open = list.firstOrNull { it.id == openId }

    BackHandler(enabled = open != null) { openId = null }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(p.background)
            .background(Brush.verticalGradient(0f to p.bgGlow.copy(alpha = 0.45f), 0.35f to p.bgGlowSecondary.copy(alpha = 0.20f), 0.75f to Color.Transparent))
    ) {
        Column(Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                IconButton(onClick = { if (open != null) openId = null else onBack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = if (ar) "رجوع" else "Back", tint = MaterialTheme.colorScheme.onBackground)
                }
                Column {
                    Text(if (ar) "التوعية الصحية" else "Education", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                    Text(
                        if (ar) "مقالات توعوية عامة. مش بديل عن الدكتور." else "General educational articles. Not a substitute for a doctor.",
                        fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            if (open != null) {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    LungCareTag(text = open.category)
                    Spacer(Modifier.height(8.dp))
                    Text(open.title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                    Spacer(Modifier.height(10.dp))
                    Text(open.body, fontSize = 14.sp, lineHeight = 22.sp, color = MaterialTheme.colorScheme.onSurface)
                    Spacer(Modifier.height(16.dp))
                    Text(
                        if (ar) "للتوعية فقط، مش تشخيص ولا نصيحة علاجية." else "For education only, not a diagnosis or treatment advice.",
                        fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(list) { article ->
                        LungCareCard(
                            modifier = Modifier.clickable { openId = article.id },
                            backgroundColor = MaterialTheme.colorScheme.surface,
                            cornerRadius = 14.dp
                        ) {
                            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Box(
                                    Modifier.size(44.dp).clip(RoundedCornerShape(10.dp)).background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) { Icon(Icons.AutoMirrored.Filled.MenuBook, null, tint = MaterialTheme.colorScheme.primary) }
                                Column(Modifier.weight(1f)) {
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                        LungCareTag(text = article.category)
                                        Text(article.readTime, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Spacer(Modifier.height(6.dp))
                                    Text(article.title, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                                    Spacer(Modifier.height(4.dp))
                                    Text(article.summary, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 16.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
