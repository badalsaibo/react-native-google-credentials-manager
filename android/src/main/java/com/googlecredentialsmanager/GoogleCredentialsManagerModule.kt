package com.googlecredentialsmanager

import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.module.annotations.ReactModule

@ReactModule(name = GoogleCredentialsManagerModule.NAME)
class GoogleCredentialsManagerModule(reactContext: ReactApplicationContext) :
  NativeGoogleCredentialsManagerSpec(reactContext) {

  override fun getName(): String {
    return NAME
  }

  // Example method
  // See https://reactnative.dev/docs/native-modules-android
  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  companion object {
    const val NAME = "GoogleCredentialsManager"
  }
}
