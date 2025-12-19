package org.example.project.firebase



//const firebaseConfig = {
//  apiKey: "AIzaSyCXqfnnJo-baBJLwpg1ZSumxrPMo5GMzMM",
//  authDomain: "global-intelligence-d4e7b.firebaseapp.com",
//  projectId: "global-intelligence-d4e7b",
//  storageBucket: "global-intelligence-d4e7b.firebasestorage.app",
//  messagingSenderId: "616569693462",
//  appId: "1:616569693462:web:b9e59c0b5c98cb4842dc37",
//  measurementId: "G-WWKZ2LGS5W"
//};

//external interface FirebaseConfig {
//    val apiKey: String
//    val authDomain: String
//    val projectId: String
//    val storageBucket: String
//    val messagingSenderId: String
//    val appId: String
//    val measurementId: String?
//}

@OptIn(ExperimentalWasmJsInterop::class)
@JsFun("""
    () => {
        import("firebase/app").then(({ initializeApp }) => {
            initializeApp({
                apiKey: "AIzaSyCXqfnnJo-baBJLwpg1ZSumxrPMo5GMzMM",
                authDomain: "global-intelligence-d4e7b.firebaseapp.com",
                projectId: "global-intelligence-d4e7b",
                storageBucket: "global-intelligence-d4e7b.appspot.com",
                messagingSenderId: "616569693462",
                appId: "1:616569693462:web:b9e59c0b5c98cb4842dc37",
                measurementId: "G-WWKZ2LGS5W"
            })
        })
    }
""")
external fun initFirebase(): Unit

//external fun createFirebaseConfig(
//    apiKey: String,
//    authDomain: String,
//    projectId: String,
//    storageBucket: String,
//    messagingSenderId: String,
//    appId: String,
//    measurementId: String?
//): FirebaseConfig
//
//
//@OptIn(ExperimentalWasmJsInterop::class)
//@JsModule("firebase/app")
//external fun initializeApp(config: FirebaseConfig): Any
//
//object FirebaseInit {
//
//    fun init() {
//        val config = createFirebaseConfig(
//            apiKey = "AIzaSyCXqfnnJo-baBJLwpg1ZSumxrPMo5GMzMM",
//            authDomain = "global-intelligence-d4e7b.firebaseapp.com",
//            projectId = "global-intelligence-d4e7b",
//            storageBucket = "global-intelligence-d4e7b.firebasestorage.app",
//            messagingSenderId = "616569693462",
//            appId = "1:616569693462:web:b9e59c0b5c98cb4842dc37",
//            measurementId = "G-WWKZ2LGS5W"
//        )
//        initializeApp(config)
//    }
//}