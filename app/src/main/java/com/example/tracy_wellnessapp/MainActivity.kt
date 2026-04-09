package com.example.tracy_wellnessapp

import android.content.Context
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

        // code comes here

//        initialize mobile ads
        MobileAds.initialize(this)

//        load interstitial ad
        loadInterstitialAd()

//        variable for UI view to show the ad
        val adView : AdView = findViewById(R.id.adview)

//        variable to store ad from admob
        val adRequest = AdRequest.Builder().build()

//        show the ad from admob in our view
        adView.loadAd(adRequest)

        val healthy_recipes_btn : Button = findViewById(R.id.healthy_recipes)

//        create a click listener
        healthy_recipes_btn.setOnClickListener {
            val intent = Intent (applicationContext, HealthyRecipesActivity::class.java)
            startActivity(intent)

//            show interstitial ad before moving
            showInterstitialAd()

        }

        // end of healthy recipe btn
        val nutrition_advice_btn : Button = findViewById(R.id.nutrition_advice)

        // create a click listener for it
        nutrition_advice_btn.setOnClickListener {
            val intent = Intent (applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)
//            show interstitial ad
            showInterstitialAd()

        }
        // end of nutrition activity
        val contact_us_btn : Button = findViewById(R.id.contact_us)

        // create a click listener
        contact_us_btn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
        // end of contact us
        val meditationBtn : Button = findViewById(R.id.mediation)
        meditationBtn.setOnClickListener {
            val intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)
        }
//        end of meditation btn
        val hydrationBtn : Button =findViewById(R.id.hydration_alert)
        hydrationBtn.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)
        }
//        end of hydration btn
        val startExerciseBtn : Button = findViewById(R.id.start_exercise)
        startExerciseBtn.setOnClickListener {
            val intent = Intent(applicationContext, StartExerciseActivity::class.java)
            startActivity(intent)
        }
//        end of start exercise btn
        val dailyMotivationBtn : Button = findViewById(R.id.daily_motivation)
        dailyMotivationBtn.setOnClickListener {
            val intent = Intent(applicationContext, StartExerciseActivity::class.java)
            startActivity(intent)
        }
//        end of daily motivation btn
        val ourServicesBtn : Button = findViewById(R.id.our_services)
        ourServicesBtn.setOnClickListener {
            val intent = Intent(applicationContext, OurServicesActivity::class.java)
            startActivity(intent)
        }
//        end of services btn
        val cheekProgressBtn : Button = findViewById(R.id.cheek_progress)
        cheekProgressBtn.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgressActivity::class.java)
            startActivity(intent)
        }
//        end of check progress btn
        val signInBtn : Button = findViewById(R.id.sign_in)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent)
        }
//        end of sign in btn
        val signUpBtn : Button = findViewById(R.id.sign_up)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignupActivity::class.java)
            startActivity(intent)
        }
    }

//    function to load interstitial ad
fun loadInterstitialAd() {
//    request from admob
    val adRequest = AdRequest.Builder().build()
//    function to load tha ad as interstitial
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

//    function to call when we want to show the ad
fun showInterstitialAd() {
    if (myInterstitialAd != null) {
        myInterstitialAd?.show(this)
    } else {
        Toast.makeText(this, "Interstitial Ad failed to load", Toast.LENGTH_SHORT).show()
    }
}
}