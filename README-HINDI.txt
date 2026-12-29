WePlay Test Pro - Android project

यह ऐप अधिकृत मैनुअल टेस्टिंग चेकलिस्ट और रिपोर्ट टेक्स्ट बनाने के लिए है। यह WePlay से कनेक्ट नहीं करता और VIP/Coins नहीं बदलता।

GitHub Actions से APK बनाने के लिए:
1. इस ZIP को Extract करें और इसके अंदर की सभी फाइल/फोल्डर repository की main branch में अपलोड करें (ZIP को अकेले repository में रखने से build नहीं होगा)।
2. GitHub में repository > Actions खोलें।
3. “Build WePlay Test Pro APK” workflow चुनें और Run workflow दबाएँ, या main पर push होने पर build अपने आप चलेगा।
4. सफल run खोलें, नीचे Artifacts में WePlayTestPro-debug-apk डाउनलोड करें।
5. ZIP artifact extract करके app-debug.apk लें और Android पर install करें।

APK बनाने के लिए GitHub Actions में cloud build चलता है; इस पैकेज में APK पहले से शामिल नहीं है।
