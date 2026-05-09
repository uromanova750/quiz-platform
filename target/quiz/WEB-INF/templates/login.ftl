<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login to Quiz Platform</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; background-color: #f4f4f4; margin: 0; }
        .login-container { background: #fff; padding: 40px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); text-align: center; }
        button { background-color: #4285F4; color: #fff; border: none; padding: 12px 24px; border-radius: 4px; font-size: 16px; cursor: pointer; margin-top: 20px; }
        button:hover { background-color: #357ae8; }
        #error { color: red; margin-top: 15px; }
    </style>
    <script type="module">
        import { initializeApp } from "https://www.gstatic.com/firebasejs/9.22.0/firebase-app.js";
        import { getAuth, signInWithPopup, GoogleAuthProvider } from "https://www.gstatic.com/firebasejs/9.22.0/firebase-auth.js";

        const firebaseConfig = {
            apiKey: "AIzaSyC1aK83wX9WPdhxDuI2DOsyn808ulWovNI",
            authDomain: "java-project1-9a95c.firebaseapp.com",
            projectId: "java-project1-9a95c",
            storageBucket: "java-project1-9a95c.firebasestorage.app",
            messagingSenderId: "347968557971",
            appId: "1:347968557971:web:70e7e89e4126afd0a08e66"
        };

        const app = initializeApp(firebaseConfig);
        const auth = getAuth(app);
        const provider = new GoogleAuthProvider();

        window.signIn = async function() {
            try {
                const result = await signInWithPopup(auth, provider);
                const idToken = await result.user.getIdToken();
                console.log("Token отримано, відправляємо на сервер...");

                const response = await fetch('auth', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                    body: 'idToken=' + encodeURIComponent(idToken)
                });

                if (response.ok) {
                    window.location.href = 'quizzes';
                } else {
                    document.getElementById('error').textContent = 'Login failed. Status: ' + response.status;
                }
            } catch (error) {
                console.error(error);
                document.getElementById('error').textContent = error.message;
            }
        };
    </script>
</head>
<body>
<div class="login-container">
    <h2>Вітаємо на Quiz Platform!</h2>
    <p>Увійдіть щоб проходити квізи</p>
    <button onclick="signIn()">Увійти через Google</button>
    <div id="error"></div>
</div>
</body>
</html>

