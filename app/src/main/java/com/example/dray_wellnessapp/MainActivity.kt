package com.example.dray_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    private var myInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Code comes here

//        initialize mobile ads
        MobileAds.initialize(applicationContext)

//        Call function to load interstitial ad
        loadInterstitialAd()

//        variable for the view to show ads
        val adView : AdView = findViewById(R.id.adview)

//      Variable to start ad received from admob server
        val adRequest = AdRequest.Builder().build()

//        Show the ad in the UI
        adView.loadAd(adRequest)

        val healthy_recipes_btn : Button = findViewById(R.id.healthy_recipes)
        val nutrition_advice_btn : Button = findViewById(R.id.nutrition_advice)
        val contuct_us_btn : Button = findViewById(R.id.contact_us)
        val meditationBtn : Button = findViewById(R.id.meditation)
        val hydrationAlertBtn : Button = findViewById(R.id.hydration_alert)
        val dailyMotivationBtn : Button = findViewById(R.id.daily_motivation)
        val checkProgressBtn : Button = findViewById(R.id.check_progress)
        val startExerciseBtn : Button = findViewById(R.id.start_exercise)
        val weeklyGoalsBtn : Button = findViewById(R.id.weekly_goals)
        val signUpBtn : Button = findViewById(R.id.signup)
        val signInBtn : Button = findViewById(R.id.signin)
        val aboutUsBtn : Button = findViewById(R.id.about)
        val ourServicesBtn : Button = findViewById(R.id.service)

        healthy_recipes_btn.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipesActivity::class.java)
            startActivity(intent)

//            Show the interstitial ad
            showInterstitialAd()
        }
//        End of healthy_recipe_btn

        nutrition_advice_btn.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)
        }
//        End of nutrition_advice_btn
        contuct_us_btn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
//        End of contuct_us_btn

        meditationBtn.setOnClickListener {
            val intent = Intent(applicationContext, MeditationActivity2::class.java)
            startActivity(intent)
        }
//       End of meditationBtn

        hydrationAlertBtn.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlertActivity2::class.java)
            startActivity(intent)
        }
//        End of HydrationAlertBtn

        dailyMotivationBtn.setOnClickListener {
            val intent = Intent(applicationContext, DailyMotivationActivity2::class.java)
            startActivity(intent)
        }
//        End of dailyMotivationBtn

        checkProgressBtn.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgressActivity2::class.java)
            startActivity(intent)
        }
//        End of checkProgressBtn

        startExerciseBtn.setOnClickListener {
            val intent = Intent(applicationContext, StartExerciseActivity2::class.java)
            startActivity(intent)
        }
//        End of startExerciseBtn

        weeklyGoalsBtn.setOnClickListener {
            val intent = Intent(applicationContext, WeeklyGoalsActivity2::class.java)
            startActivity(intent)
        }
//        End of weeklyGoalsBtn

        signUpBtn.setOnClickListener {
            intent = Intent(applicationContext, SignUpActivity2::class.java)
            startActivity(intent)
        }
//        End of signUpBtn

        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity2::class.java)
            startActivity(intent)
        }
//        End of signInBtn

        aboutUsBtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity2::class.java)
            startActivity(intent)
        }
//        End of aboutUsBtn

        ourServicesBtn.setOnClickListener {
            val intent = Intent(applicationContext, OurServicesActivity2::class.java)
            startActivity(intent)
        }
//        End of ourServicesBtn
    }

//    Function to load interstitial ad
fun loadInterstitialAd() {
//    request ad from admob servers
    val adRequest = AdRequest.Builder().build()

//    Function to load the add
    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback() {
            override fun onAdLoaded(ad: InterstitialAd) {
                myInterstitialAd = ad
            }

            override fun onAdFailedToLoad(error: LoadAdError) {
                myInterstitialAd = null
            }
        }
    )
}

//    functionn to show the ad
fun showInterstitialAd() {
    if(myInterstitialAd != null) {
        myInterstitialAd?.show(this)
    }else {
        Toast.makeText(this, "Ad not loaded", Toast.LENGTH_SHORT).show()
    }
}
}