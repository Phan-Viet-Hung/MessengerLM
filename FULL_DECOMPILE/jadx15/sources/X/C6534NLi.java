package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.unifiedintent.UnifiedIntentParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NLi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6534NLi extends Vuw implements Function0 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ EditCanvasMediaParams $editCanvasMediaParams;
    public final /* synthetic */ 6VJ $entryPoint;
    public final /* synthetic */ FbUserSession $foaUserSession;
    public final /* synthetic */ 0YG $fragmentManager;
    public final /* synthetic */ ImagineEditCanvasParams $imagineEditCanvasParams;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ NR6 $navigationObjectSet;
    public final /* synthetic */ N58 $resultListener;
    public final /* synthetic */ String $surfaceSessionId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6534NLi(Context context, 0YG r3, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, N58 n58, 6VJ r7, NR6 nr6, EditCanvasMediaParams editCanvasMediaParams, ImagineEditCanvasParams imagineEditCanvasParams, String str) {
        super(0);
        this.$entryPoint = r7;
        this.$foaUserSession = fbUserSession;
        this.$surfaceSessionId = str;
        this.$editCanvasMediaParams = editCanvasMediaParams;
        this.$context = context;
        this.$resultListener = n58;
        this.$imagineEditCanvasParams = imagineEditCanvasParams;
        this.$navigationObjectSet = nr6;
        this.$fragmentManager = r3;
        this.$lifecycleOwner = lifecycleOwner;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke() throws 0Up {
        if (this.$entryPoint == 6VJ.A08 && 18k.A1Y(AbstractC1600L6t.A0V(this.$foaUserSession), 72342754097770789L)) {
            ImagineSource imagineSourceA00 = MSR.A00(this.$entryPoint);
            String str = this.$surfaceSessionId;
            if (str == null) {
                str = "";
            }
            EditCanvasMediaParams editCanvasMediaParams = this.$editCanvasMediaParams;
            String strA0f = 18l.A0f();
            MEJ mej = MEJ.Default;
            csz.A0g(editCanvasMediaParams);
            UnifiedIntentParams unifiedIntentParams = new UnifiedIntentParams();
            unifiedIntentParams.A02 = imagineSourceA00;
            unifiedIntentParams.A0C = str;
            unifiedIntentParams.A05 = strA0f;
            unifiedIntentParams.A01 = editCanvasMediaParams;
            unifiedIntentParams.A0D = true;
            unifiedIntentParams.A0A = null;
            unifiedIntentParams.A09 = "messenger_long_press";
            unifiedIntentParams.A08 = null;
            unifiedIntentParams.A03 = null;
            unifiedIntentParams.A00 = mej;
            unifiedIntentParams.A04 = null;
            unifiedIntentParams.A0B = null;
            unifiedIntentParams.A07 = null;
            unifiedIntentParams.A06 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Context context = this.$context;
            FbUserSession fbUserSession = this.$foaUserSession;
            csz.A0n(fbUserSession);
            N4V n4v = new N4V(fbUserSession);
            N58 n58 = this.$resultListener;
            L82 l82A01 = L82.A01(129);
            csz.A0n(context);
            csz.A0h(n58);
            C1633L8a c1633L8a = new C1633L8a(context, fbUserSession, n4v, unifiedIntentParams, n58, l82A01);
            if (unifiedIntentParams.A03 != MC5.FACE_SWAP || 1Y8.A0l(fbUserSession, "face_swap_has_seen_nux")) {
                c1633L8a.invoke();
            } else {
                1Y8.A0S(context, fbUserSession, C6570NMs.A00(fbUserSession, c1633L8a, 9), C6570NMs.A00(fbUserSession, c1633L8a, 10));
            }
        } else {
            Context context2 = this.$context;
            FbUserSession fbUserSession2 = this.$foaUserSession;
            ImagineEditCanvasParams imagineEditCanvasParams = this.$imagineEditCanvasParams;
            csz.A0n(fbUserSession2);
            N4V n4v2 = new N4V(fbUserSession2);
            N58 n59 = this.$resultListener;
            AbstractC5294Mlo.A01(context2, this.$lifecycleOwner, this.$navigationObjectSet, new N0C(this.$fragmentManager, "EDIT_CANVAS_DIALOG"), fbUserSession2, imagineEditCanvasParams, n4v2, n59, L82.A01(126));
        }
        return Unit.INSTANCE;
    }
}
