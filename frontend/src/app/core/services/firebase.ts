import { initializeApp } from "firebase/app";
import { getAuth, GoogleAuthProvider } from "firebase/auth";
import { getFirestore } from "firebase/firestore";
import { environment } from "../../../environments/environment";

const firebaseConfig = {
    apiKey: environment.firebaseConfig.FIREBASE_API_KEY,
    authDomain: environment.firebaseConfig.FIREBASE_AUTH_DOMAIN,
    projectId: environment.firebaseConfig.FIREBASE_PROJECT_ID,
    storageBucket: environment.firebaseConfig.FIREBASE_BUCKET,
    messagingSenderId: environment.firebaseConfig.FIREBASE_MESSAGING,
    appId: environment.firebaseConfig.FIREBASE_APP_ID
};

const app = initializeApp(firebaseConfig);
export const auth = getAuth(app);
export const googleProvider = new GoogleAuthProvider();
export const firestore = getFirestore(app);