import GoogleCredentialsManager from './NativeGoogleCredentialsManager';

export function multiply(a: number, b: number): number {
  return GoogleCredentialsManager.multiply(a, b);
}
