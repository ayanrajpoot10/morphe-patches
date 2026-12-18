package app.patches.crex

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.methodCall
import app.morphe.patcher.opcode
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.Opcode

internal object AdsEligible : Fingerprint(
    definingClass = Constants.MY_APPLICATION,
    returnType = "Z",
    parameters = listOf(),
    filters = listOf(
        string("expiry_date"),
        string("0000-00-00"),
        methodCall(definingClass = "Ljava/util/Date;", name = "after"),
    ),
)

internal object HomeExpiryCheck : Fingerprint(
    definingClass = Constants.HOME_ACTIVITY,
    returnType = "V",
    parameters = listOf(),
    filters = listOf(
        string("payment"),
        string("expiry_date"),
        methodCall(definingClass = "Ljava/util/Date;", name = "after"),
        opcode(Opcode.SPUT_BOOLEAN),
    ),
)

internal object SplashLoader : Fingerprint(
    definingClass = Constants.SPLASH_ACTIVITY,
    returnType = "V",
    parameters = listOf(),
    filters = listOf(
        string("splash_screen_url"),
        string("splash_lottie"),
    ),
)

internal object SplashTimer : Fingerprint(
    definingClass = Constants.SPLASH_ACTIVITY,
    returnType = "V",
    parameters = listOf("Landroid/os/Bundle;"),
    filters = listOf(
        string("splash_time"),
        methodCall(definingClass = "Landroid/content/SharedPreferences;", name = "getInt"),
    ),
)

internal object SplashBackground : Fingerprint(
    definingClass = Constants.SPLASH_ACTIVITY,
    returnType = "V",
    parameters = listOf(),
    filters = listOf(
        fieldAccess(type = "Landroid/graphics/drawable/Drawable;", opcode = Opcode.IGET_OBJECT),
        methodCall(definingClass = "Landroid/view/Window;", name = "setBackgroundDrawable"),
    ),
)
