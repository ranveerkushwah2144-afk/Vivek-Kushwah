package com.example.data

import com.example.model.AiResourceItem
import com.example.model.AiToolMode
import com.example.model.AppLanguage
import com.example.model.BilingualText
import com.example.model.ResourceCategory
import com.example.model.ServiceAccent
import com.example.model.ServiceItem

object StudioContentCatalog {

    val brandName = "KEVIV AI"
    val creatorEmail = "contact@kevivai.com"

    val heroKicker = BilingualText(
        en = "Welcome to My Digital World",
        hi = "मेरी डिजिटल दुनिया में आपका स्वागत है"
    )

    val heroGreeting = BilingualText(
        en = "नमस्ते! Welcome to KEVIV AI.",
        hi = "नमस्ते! KEVIV AI में आपका स्वागत है।"
    )

    val heroSubtitle = BilingualText(
        en = "Your destination for Artificial Intelligence, Technology, Digital Creativity and Online Learning.",
        hi = "आर्टिफिशियल इंटेलिजेंस, टेक्नोलॉजी, डिजिटल क्रिएटिविटी और ऑनलाइन लर्निंग के लिए आपका प्रमुख केंद्र।"
    )

    val aboutHeading = BilingualText(
        en = "About Me | मेरे बारे में",
        hi = "मेरे बारे में | About Me"
    )

    val aboutTitle = BilingualText(
        en = "Hi, I'm Vivek",
        hi = "नमस्ते, मैं विवेक हूँ"
    )

    val aboutBio = BilingualText(
        en = "I am Vivek. I am passionate about AI, technology and creating useful digital solutions.",
        hi = "मैं विवेक हूँ। मुझे AI, टेक्नोलॉजी और उपयोगी डिजिटल समाधान बनाने का गहरा जुनून है।"
    )

    val aboutMission = BilingualText(
        en = "मेरा उद्देश्य AI और टेक्नोलॉजी को सभी के लिए आसान बनाना है।",
        hi = "मेरा उद्देश्य AI और टेक्नोलॉजी को सभी के लिए आसान बनाना है।"
    )

    val servicesHeading = BilingualText(
        en = "My Services | मेरी सेवाएँ",
        hi = "मेरी सेवाएँ | My Services"
    )

    val servicesSubtitle = BilingualText(
        en = "Practical digital craft blending AI automation, media production, and accessible education.",
        hi = "AI ऑटोमेशन, मीडिया प्रोडक्शन और सरल ऑनलाइन शिक्षा का व्यावहारिक संगम।"
    )

    val exploreHeading = BilingualText(
        en = "Explore AI | AI की दुनिया",
        hi = "AI की दुनिया | Explore AI"
    )

    val exploreSubtitle = BilingualText(
        en = "Discover useful AI tools, tutorials and digital resources.",
        hi = "उपयोगी AI टूल्स, ट्यूटोरियल और डिजिटल संसाधन एक्सप्लोर करें।"
    )

    val contactHeading = BilingualText(
        en = "Contact Me",
        hi = "संपर्क करें | Contact Me"
    )

    val contactSubtitle = BilingualText(
        en = "Have a project, dubbing request, or AI training idea? Send a brief directly to Vivek.",
        hi = "क्या आपके पास कोई प्रोजेक्ट, ऑडियो डबिंग या AI लर्निंग आइडिया है? सीधे विवेक को संदेश भेजें।"
    )

    val copyrightFooter = BilingualText(
        en = "© 2026 KEVIV AI. All Rights Reserved.",
        hi = "© 2026 KEVIV AI. सर्वाधिकार सुरक्षित।"
    )

    val services: List<ServiceItem> = listOf(
        ServiceItem(
            id = "ai_tools",
            title = BilingualText("AI Tools and Technology", "AI टूल्स और टेक्नोलॉजी"),
            badge = BilingualText("CORE AI", "मुख्य AI"),
            shortDescription = BilingualText(
                "Custom AI workflows, prompt systems, and practical automation for creators and businesses.",
                "क्रिएटर्स और व्यवसायों के लिए कस्टम AI वर्कफ़्लो, प्रॉम्प्ट सिस्टम और स्मार्ट ऑटोमेशन।"
            ),
            fullDescription = BilingualText(
                "From integrating modern generative AI tools into daily workflows to building fast, reliable automation pipelines, I help you save hours and scale output without technical overwhelm.",
                "दैनिक कार्यों में आधुनिक जनरेटिव AI टूल्स को जोड़ने से लेकर तेज़ और विश्वसनीय ऑटोमेशन बनाने तक, मैं बिना तकनीकी जटिलता के आपका समय बचाने में मदद करता हूँ।"
            ),
            deliverablesEn = listOf(
                "AI tool stack setup & workflow design",
                "Custom prompt libraries for teams & creators",
                "Automation prototypes & productivity consulting"
            ),
            deliverablesHi = listOf(
                "AI टूल स्टैक सेटअप और वर्कफ़्लो डिज़ाइन",
                "टीम और क्रिएटर्स के लिए कस्टम प्रॉम्प्ट लाइब्रेरी",
                "ऑटोमेशन प्रोटोटाइप और प्रोडक्टिविटी परामर्श"
            ),
            turnaround = BilingualText("3–7 days", "3–7 दिन"),
            accent = ServiceAccent.CYAN
        ),
        ServiceItem(
            id = "video_editing",
            title = BilingualText("Video Editing", "वीडियो एडिटिंग"),
            badge = BilingualText("MEDIA", "मीडिया"),
            shortDescription = BilingualText(
                "Dynamic cuts, motion captions, pacing, and sound design for YouTube, Reels, and courses.",
                "YouTube, रील्स और ऑनलाइन कोर्स के लिए आकर्षक एडिटिंग, मोशन कैप्शन और साउंड डिज़ाइन।"
            ),
            fullDescription = BilingualText(
                "High-retention storytelling built for modern audiences—combining clean pacing, animated bilingual captions, B-roll rhythm, and crisp audio mastering.",
                "आधुनिक दर्शकों के लिए उच्च-एंगेजमेंट स्टोरीटेलिंग—सटीक पेसिंग, एनिमेटेड द्विभाषी कैप्शन, बी-रोल रिदम और साफ़ ऑडियो मास्टरिंग के साथ।"
            ),
            deliverablesEn = listOf(
                "YouTube long-form & Shorts/Reels editing",
                "Animated English & Hindi subtitles",
                "Color grading & clean sound mixing"
            ),
            deliverablesHi = listOf(
                "YouTube लॉन्ग-फॉर्म और शॉर्ट्स/रील्स एडिटिंग",
                "एनिमेटेड अंग्रेजी और हिंदी सबटाइटल",
                "कलर ग्रेडिंग और क्लियर साउंड मिक्सिंग"
            ),
            turnaround = BilingualText("2–5 days", "2–5 दिन"),
            accent = ServiceAccent.VIOLET
        ),
        ServiceItem(
            id = "hindi_content",
            title = BilingualText("Hindi Content Creation", "हिंदी कंटेंट क्रिएशन"),
            badge = BilingualText("CREATOR", "क्रिएटर"),
            shortDescription = BilingualText(
                "Engaging Hindi tech explainers, scripts, and educational storytelling that connect deeply.",
                "सरल और प्रभावी हिंदी टेक एक्सप्लेनर, स्क्रिप्ट और शैक्षिक कंटेंट जो दर्शकों से सीधे जुड़ता है।"
            ),
            fullDescription = BilingualText(
                "Complex AI and software concepts translated into natural, relatable Hindi—crafted for YouTube, social media series, product launches, and learning portals.",
                "जटिल AI और सॉफ्टवेयर विषयों को सहज, रोचक हिंदी में प्रस्तुत करना—YouTube, सोशल मीडिया सीरीज़, प्रोडक्ट लॉन्च और लर्निंग पोर्टल्स के लिए।"
            ),
            deliverablesEn = listOf(
                "Research-backed Hindi video & carousel scripts",
                "Tech & AI explainers in simple everyday Hindi",
                "Localized brand messaging & hooks"
            ),
            deliverablesHi = listOf(
                "रिसर्च-आधारित हिंदी वीडियो और कैरोसेल स्क्रिप्ट",
                "सरल आम बोलचाल की हिंदी में टेक और AI एक्सप्लेनर",
                "लोकलाइज़्ड ब्रांड मैसेजिंग और हुक्स"
            ),
            turnaround = BilingualText("2–4 days", "2–4 दिन"),
            accent = ServiceAccent.MINT
        ),
        ServiceItem(
            id = "digital_solutions",
            title = BilingualText("Digital Solutions", "डिजिटल सॉल्यूशंस"),
            badge = BilingualText("BUILD", "निर्माण"),
            shortDescription = BilingualText(
                "Modern digital products, creator portals, and tech consulting tailored to real needs.",
                "वास्तविक ज़रूरतों के अनुसार आधुनिक डिजिटल प्रोडक्ट्स, क्रिएटर पोर्टल और टेक परामर्श।"
            ),
            fullDescription = BilingualText(
                "End-to-end digital execution—from landing experiences and content systems to AI-assisted micro-tools designed for creators, educators, and growing brands.",
                "शुरुआत से अंत तक डिजिटल निर्माण—क्रिएटर्स, शिक्षकों और उभरते ब्रांड्स के लिए लैंडिंग अनुभव, कंटेंट सिस्टम और AI-सक्षम टूल्स।"
            ),
            deliverablesEn = listOf(
                "Digital presence & portfolio architecture",
                "Creator toolkits & interactive web/mobile flows",
                "End-to-end launch guidance"
            ),
            deliverablesHi = listOf(
                "डिजिटल प्रेज़ेंस और पोर्टफोलियो आर्किटेक्चर",
                "क्रिएटर टूलकिट और इंटरैक्टिव वेब/मोबाइल फ़्लो",
                "शुरुआत से लॉन्च तक संपूर्ण मार्गदर्शन"
            ),
            turnaround = BilingualText("1–2 weeks", "1–2 सप्ताह"),
            accent = ServiceAccent.CYAN
        ),
        ServiceItem(
            id = "online_learning",
            title = BilingualText("Online Learning", "ऑनलाइन लर्निंग"),
            badge = BilingualText("LEARN", "सीखें"),
            shortDescription = BilingualText(
                "Step-by-step AI literacy, tutorials, and practical workshops built for every learner.",
                "हर स्तर के विद्यार्थियों के लिए सरल स्टेप-बाय-स्टेप AI शिक्षा, ट्यूटोरियल और वर्कशॉप।"
            ),
            fullDescription = BilingualText(
                "Making AI & technology effortless to learn—structured modules, real-world demos, and guided practice in both Hindi and English.",
                "AI और टेक्नोलॉजी को सीखना बेहद आसान बनाना—हिंदी और अंग्रेजी दोनों में व्यवस्थित मॉड्यूल, वास्तविक डेमो और प्रैक्टिकल अभ्यास।"
            ),
            deliverablesEn = listOf(
                "Beginner-to-pro AI tool workshops",
                "Structured bilingual learning guides",
                "1-on-1 mentorship & Q&A sessions"
            ),
            deliverablesHi = listOf(
                "शुरुआती से प्रो लेवल AI टूल वर्कशॉप",
                "व्यवस्थित द्विभाषी लर्निंग गाइड्स",
                "1-ऑन-1 मेंटरशिप और प्रश्नोत्तर सत्र"
            ),
            turnaround = BilingualText("Flexible", "लचीला समय"),
            accent = ServiceAccent.MINT
        ),
        ServiceItem(
            id = "audio_dubbing",
            title = BilingualText("AUDIO DUBBING", "ऑडियो डबिंग"),
            badge = BilingualText("STUDIO", "स्टूडियो"),
            shortDescription = BilingualText(
                "Studio-grade Hindi & English audio dubbing, voice localization, and lip-sync script prep.",
                "स्टूडियो-स्तरीय हिंदी और अंग्रेजी ऑडियो डबिंग, वॉइस लोकलाइज़ेशन और सटीक टाइमिंग स्क्रिप्ट।"
            ),
            fullDescription = BilingualText(
                "Bring your videos, tutorials, and courses to millions of new listeners with expressive, culturally natural Hindi audio dubbing and tight timing alignment.",
                "अपने वीडियो, ट्यूटोरियल और कोर्स को करोड़ों नए श्रोताओं तक पहुँचाएँ—भावपूर्ण, स्वाभाविक हिंदी ऑडियो डबिंग और सटीक टाइम-सिंक के साथ।"
            ),
            deliverablesEn = listOf(
                "English-to-Hindi natural script adaptation",
                "Expressive studio voiceover & pacing match",
                "Noise-cleaned, broadcast-ready audio stems"
            ),
            deliverablesHi = listOf(
                "अंग्रेजी से हिंदी स्वाभाविक स्क्रिप्ट रूपांतरण",
                "भावपूर्ण स्टूडियो वॉइसओवर और टाइमिंग मिलान",
                "नॉइज़-मुक्त, ब्रॉडकास्ट-तैयार ऑडियो फ़ाइलें"
            ),
            turnaround = BilingualText("2–4 days", "2–4 दिन"),
            accent = ServiceAccent.VIOLET
        )
    )

    val resources: List<AiResourceItem> = listOf(
        AiResourceItem(
            id = "res_prompt_blueprint",
            title = BilingualText(
                "5-Part Creator Prompt Blueprint",
                "क्रिएटर प्रॉम्प्ट ब्लूप्रिंट (5 भाग)"
            ),
            subtitle = BilingualText(
                "Structure Role, Context, Format, Tone, and Constraints to get clean AI outputs on the first try.",
                "पहली ही बार में सटीक AI परिणाम पाने के लिए रोल, संदर्भ, फॉर्मेट, टोन और सीमाएँ तय करना सीखें।"
            ),
            stepsOrHighlightsEn = listOf(
                "1. Assign a clear expert role",
                "2. Give audience & language context",
                "3. Specify output structure & length"
            ),
            stepsOrHighlightsHi = listOf(
                "1. स्पष्ट विशेषज्ञ भूमिका (Role) दें",
                "2. दर्शक और भाषा का संदर्भ बताएं",
                "3. आउटपुट का फॉर्मेट और लंबाई तय करें"
            ),
            category = ResourceCategory.TUTORIALS,
            durationOrTag = BilingualText("5 min guide", "5 मिनट गाइड"),
            starterPrompt = BilingualText(
                "Create a YouTube explainer script prompt about how generative AI helps students learn faster",
                "छात्रों को तेज़ी से सीखने में जनरेटिव AI कैसे मदद करता है, इस पर एक YouTube एक्सप्लेनर स्क्रिप्ट प्रॉम्प्ट बनाएं"
            ),
            targetToolMode = AiToolMode.PROMPT_STUDIO
        ),
        AiResourceItem(
            id = "res_dubbing_pipeline",
            title = BilingualText(
                "English-to-Hindi Audio Dubbing Workflow",
                "अंग्रेजी से हिंदी ऑडियो डबिंग वर्कफ़्लो"
            ),
            subtitle = BilingualText(
                "Adapt pacing and idiomatic phrasing so dubbed Hindi audio feels native instead of literal.",
                "शब्द-दर-शब्द अनुवाद के बजाय स्वाभाविक बोलचाल और सही टाइमिंग के साथ हिंदी डबिंग तैयार करें।"
            ),
            stepsOrHighlightsEn = listOf(
                "1. Match syllable count to scene duration",
                "2. Keep familiar tech terms conversational",
                "3. Mark breath pauses and vocal energy"
            ),
            stepsOrHighlightsHi = listOf(
                "1. सीन के समय के अनुसार शब्दों की लंबाई मिलाएं",
                "2. सामान्य टेक शब्दों को सहज रखें",
                "3. विराम (Pause) और आवाज़ के उतार-चढ़ाव को चिह्नित करें"
            ),
            category = ResourceCategory.AUDIO_VIDEO,
            durationOrTag = BilingualText("Dubbing Lab", "डबिंग लैब"),
            starterPrompt = BilingualText(
                "A 45-second tech reel introducing 3 free AI tools that automate daily video captions and thumbnails.",
                "एक 45-सेकंड की टेक रील जो 3 उपयोगी AI टूल्स बताती है जो वीडियो कैप्शन और थंबनेल आसान बनाते हैं।"
            ),
            targetToolMode = AiToolMode.DUBBING_HELPER
        ),
        AiResourceItem(
            id = "res_video_hooks",
            title = BilingualText(
                "High-Retention Video Hook Generator",
                "हाई-रिटेंशन वीडियो हुक जनरेटर"
            ),
            subtitle = BilingualText(
                "Turn any tech or educational topic into curiosity-driven 5-second opening hooks for Shorts & Reels.",
                "किसी भी टेक या शैक्षिक विषय को Shorts और Reels के लिए 5-सेकंड के आकर्षक हुक में बदलें।"
            ),
            stepsOrHighlightsEn = listOf(
                "Pattern interrupt in first 2 seconds",
                "Clear viewer promise without clickbait",
                "Bilingual caption rhythm for retention"
            ),
            stepsOrHighlightsHi = listOf(
                "पहले 2 सेकंड में दर्शक का ध्यान आकर्षित करें",
                "बिना क्लिकबेट के स्पष्ट लाभ बताएं",
                "बेहतर रिटेंशन के लिए द्विभाषी कैप्शन का उपयोग करें"
            ),
            category = ResourceCategory.AI_TOOLS,
            durationOrTag = BilingualText("Creator Tool", "क्रिएटर टूल"),
            starterPrompt = BilingualText(
                "3 high-retention hooks for a Hindi tutorial on editing Reels twice as fast with AI.",
                "AI की मदद से दोगुनी तेज़ी से Reels एडिट करने के हिंदी ट्यूटोरियल के लिए 3 शानदार हुक्स बनाएं।"
            ),
            targetToolMode = AiToolMode.PROMPT_STUDIO
        ),
        AiResourceItem(
            id = "res_ai_basics_hindi",
            title = BilingualText(
                "AI & LLMs Explained Simply",
                "AI और LLM को सरल भाषा में समझें"
            ),
            subtitle = BilingualText(
                "Zero-jargon fundamentals: tokens, prompts, multimodal AI, and safe everyday adoption.",
                "बिना कठिन शब्दों के AI के मूल सिद्धांत: प्रॉम्प्ट, मल्टीमॉडल AI और सुरक्षित उपयोग।"
            ),
            stepsOrHighlightsEn = listOf(
                "How AI predicts language patterns",
                "When to use AI vs human judgment",
                "Privacy & fact-checking habits"
            ),
            stepsOrHighlightsHi = listOf(
                "AI भाषा के पैटर्न को कैसे समझता है",
                "AI बनाम मानवीय निर्णय का सही संतुलन",
                "प्राइवेसी और फैक्ट-चेकिंग की आदतें"
            ),
            category = ResourceCategory.TUTORIALS,
            durationOrTag = BilingualText("Beginner 101", "शुरुआती गाइड"),
            starterPrompt = BilingualText(
                "Explain what an LLM and tokens are in simple everyday terms with a relatable analogy.",
                "LLM और टोकन क्या होते हैं, इसे एक सरल रोज़मर्रा के उदाहरण के साथ समझाएं।"
            ),
            targetToolMode = AiToolMode.AI_TUTOR
        ),
        AiResourceItem(
            id = "res_audio_clean",
            title = BilingualText(
                "Clean Studio Voiceover Checklist",
                "क्लियर स्टूडियो वॉइसओवर चेकलिस्ट"
            ),
            subtitle = BilingualText(
                "Quick acoustic setup and AI enhancement habits for crisp Hindi & English voice recordings.",
                "स्पष्ट हिंदी और अंग्रेजी वॉइस रिकॉर्डिंग के लिए आसान एकॉस्टिक सेटअप और AI एन्हांसमेंट टिप्स।"
            ),
            stepsOrHighlightsEn = listOf(
                "6-inch off-axis mic placement",
                "Room echo dampening with soft furnishings",
                "Consistent LUFS loudness & de-essing"
            ),
            stepsOrHighlightsHi = listOf(
                "माइक से 6 इंच की सही दूरी और एंगल",
                "कमरे की गूँज कम करने के आसान उपाय",
                "संतुलित लाउडनेस और साफ़ ऑडियो प्रोसेसिंग"
            ),
            category = ResourceCategory.AUDIO_VIDEO,
            durationOrTag = BilingualText("Audio Guide", "ऑडियो गाइड"),
            starterPrompt = BilingualText(
                "What are the 5 quickest ways to improve voice clarity for a home dubbing setup?",
                "होम डबिंग सेटअप में आवाज़ की स्पष्टता बढ़ाने के 5 सबसे तेज़ तरीके क्या हैं?"
            ),
            targetToolMode = AiToolMode.AI_TUTOR
        )
    )

    val starterPromptsPromptStudio: List<BilingualText> = listOf(
        BilingualText("YouTube AI Tutorial Plan", "YouTube AI ट्यूटोरियल प्लान"),
        BilingualText("Reels Script in Hindi", "हिंदी Reels स्क्रिप्ट"),
        BilingualText("Course Module Outline", "ऑनलाइन कोर्स आउटलाइन")
    )

    val starterPromptsDubbing: List<BilingualText> = listOf(
        BilingualText(
            "30s intro explaining how AI dubbing helps creators reach global audiences",
            "30 सेकंड का परिचय: AI डबिंग क्रिएटर्स को नए दर्शकों तक पहुँचने में कैसे मदद करती है"
        ),
        BilingualText(
            "Product demo voiceover for a smart productivity mobile app",
            "स्मार्ट प्रोडक्टिविटी मोबाइल ऐप के लिए प्रोडक्ट डेमो वॉइसओवर"
        )
    )

    val starterPromptsTutor: List<BilingualText> = listOf(
        BilingualText("How can I start learning AI as a beginner?", "शुरुआती स्तर पर AI सीखना कैसे शुरू करें?"),
        BilingualText("Tips for better Hindi video scripts?", "बेहतर हिंदी वीडियो स्क्रिप्ट कैसे लिखें?"),
        BilingualText("How does audio dubbing timing work?", "ऑडियो डबिंग में टाइमिंग कैसे मिलाई जाती है?")
    )

    val dubbingTones: List<BilingualText> = listOf(
        BilingualText("Warm & Energetic", "ऊर्जावान और मधुर"),
        BilingualText("Calm Educator", "शांत शिक्षक"),
        BilingualText("Crisp Tech Reviewer", "तेज़ और सटीक टेक शैली")
    )

    fun serviceTitleById(id: String, language: AppLanguage): String =
        services.firstOrNull { it.id == id }?.title?.get(language) ?: services.first().title.get(language)
}
