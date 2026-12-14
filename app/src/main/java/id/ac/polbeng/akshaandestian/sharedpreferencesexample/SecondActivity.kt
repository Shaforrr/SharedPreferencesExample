package id.ac.polbeng.akshaandestian.sharedpreferencesexample

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.akshaandestian.sharedpreferencesexample.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLoad.setOnClickListener {
            val pref = getSharedPreferences(
                MainActivity.PREF_NAME,
                Context.MODE_PRIVATE
            )

            val firstName = pref.getString("firstName", "") ?: ""
            val lastName = pref.getString("lastName", "") ?: ""

            binding.tvOutput.text = "$firstName $lastName"
        }
    }

    override fun onResume() {
        super.onResume()
        binding.tvOutput.text = "Click Button Load Data"
    }
}
