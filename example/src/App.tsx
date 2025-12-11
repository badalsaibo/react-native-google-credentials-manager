import { Text, View, StyleSheet, Button, Alert } from 'react-native';
import {
  multiply,
  getAndroidVersion,
  signIn,
} from 'react-native-google-credentials-manager';

const result = multiply(3, 7);

export default function App() {
  const handleGetAndroidVersion = () => {
    const version = getAndroidVersion();
    Alert.alert('Android Version', version);
  };
  return (
    <View style={styles.container}>
      <Text style={{ color: 'white' }}>Result: {result}</Text>
      <Button onPress={handleGetAndroidVersion} title="Android version" />
      <Button
        onPress={() => {
          signIn('serverClientId')
            .then((token) => Alert.alert('ID Token', token))
            .catch((error) => Alert.alert('Error', error.message));
        }}
        title="Sign In with Google"
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
  },
});
