import GoogleCredentialsManager from './NativeGoogleCredentialsManager';

export function multiply(a: number, b: number): number {
  return GoogleCredentialsManager.multiply(a, b);
}

export function getAndroidVersion(): string {
  return GoogleCredentialsManager.getAndroidVersion();
}

export function signIn(serverClientId: string): Promise<string> {
  return GoogleCredentialsManager.signIn(serverClientId);
}
