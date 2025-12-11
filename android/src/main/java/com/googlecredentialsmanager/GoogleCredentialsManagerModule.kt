package com.googlecredentialsmanager

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialException
import com.google.android.libraries.identity.googleid.GetGoogleIdOption

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.module.annotations.ReactModule

@ReactModule(name = GoogleCredentialsManagerModule.NAME)
class GoogleCredentialsManagerModule(private val reactContext: ReactApplicationContext) :
  NativeGoogleCredentialsManagerSpec(reactContext) {

  override fun getName(): String {
    return NAME
  }

  // Example method
  // See https://reactnative.dev/docs/native-modules-android
  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  override fun getAndroidVersion(): String {
    return android.os.Build.VERSION.RELEASE ?: "unknown"
  }

  override fun signIn(serverClientId: String, promise: Promise) {
    val activityContext = reactContext.currentActivity

    if (activityContext == null) {
      promise.reject("NO_ACTIVITY", "Current activity is null")
      return
    }

    val credentialManager = CredentialManager.create(activityContext)

    val googleIdOption = GetGoogleIdOption.Builder()
      .setServerClientId(serverClientId) // ✅ User-passed value
      .setFilterByAuthorizedAccounts(false) // 👈 Show all accounts
      .setAutoSelectEnabled(false)          // 👈 Force account picker UI
      .build()

    val request = GetCredentialRequest.Builder()
      .addCredentialOption(googleIdOption)
      .build()

    CoroutineScope(Dispatchers.Main).launch {
      try {
        val response: GetCredentialResponse = credentialManager.getCredential(
          context = activityContext,
          request = request
        )

        val credential = response.credential
        val data = credential.data

        val idToken = data.getString("googleIdToken") ?: ""
        val displayName = data.getString("displayName") ?: ""
        val profilePicture = data.getString("profilePictureUri") ?: ""

        promise.resolve(idToken) // You can return displayName, etc. as a map too

      } catch (e: GetCredentialException) {
        promise.reject("CREDENTIAL_ERROR", e.localizedMessage)
      } catch (e: Exception) {
        promise.reject("UNEXPECTED_ERROR", e.localizedMessage)
      }
    }
  }

  companion object {
    const val NAME = "GoogleCredentialsManager"
  }
}
