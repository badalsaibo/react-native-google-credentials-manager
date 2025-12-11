import type { TurboModule } from 'react-native';
import { TurboModuleRegistry } from 'react-native';

export interface Spec extends TurboModule {
  multiply(a: number, b: number): number;
  getAndroidVersion(): string;
  /**
   * Shows Google account picker and returns the ID token.
   */
  signIn(serverClientId: string): Promise<string>; // ID Token
}

export default TurboModuleRegistry.getEnforcing<Spec>(
  'GoogleCredentialsManager'
);
