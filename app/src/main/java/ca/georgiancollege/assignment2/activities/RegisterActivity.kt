package ca.georgiancollege.assignment2.activities

import android.content.Intent
import android.os.Bundle
import ca.georgiancollege.assignment2.databinding.ActivityRegisterBinding
import android.security.identity.IdentityCredentialStore
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity()
{
   private lateinit var binding: ActivityRegisterBinding
   private lateinit var auth: FirebaseAuth

   override fun onCreate(savedInstanceState: Bundle?)
   {
      super.onCreate(savedInstanceState)
      binding = ActivityRegisterBinding.inflate(layoutInflater)
      setContentView(binding.root)

      auth = FirebaseAuth.getInstance()

      binding.registerButton.setOnClickListener {
         val email = binding.emailField.text.toString().trim()
         val password = binding.passwordField.text.toString().trim()

         if (email.isEmpty() || password.isEmpty())
         {
            Toast.makeText(this, "All the fields are required", Toast.LENGTH_SHORT).show()
            return@setOnClickListener
         }
         auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
               if (it.isSuccessful)
               {
                  Toast.makeText(this, "Registration Complete", Toast.LENGTH_SHORT).show()
                  startActivity(Intent(this, LoginActivity::class.java))
                  finish()
               }
               else
               {
                  Toast.makeText(this, "Registration Failed:", Toast.LENGTH_SHORT).show()
               }
            }
      }
      binding.toLoginText.setOnClickListener {
         finish()
      }
   }
}