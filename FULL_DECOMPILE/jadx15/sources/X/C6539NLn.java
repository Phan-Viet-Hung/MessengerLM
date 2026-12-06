package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6539NLn extends Vuw implements Function0 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ 6VJ $entryPoint;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ FbUserSession $foaUserSession;
    public final /* synthetic */ 4So $lsThreadType;
    public final /* synthetic */ N54 $resultListener;
    public final /* synthetic */ String $surfaceSessionId;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ boolean $useIcebreakersOnFnfThread;
    public final /* synthetic */ boolean $useIcebreakersOnMetaAIThread;
    public final /* synthetic */ 5xj this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6539NLn(Context context, 4So r3, FbUserSession fbUserSession, FbUserSession fbUserSession2, 5xj r6, ThreadKey threadKey, N54 n54, 6VJ r9, String str, boolean z, boolean z2) {
        super(0);
        this.$useIcebreakersOnMetaAIThread = z;
        this.$useIcebreakersOnFnfThread = z2;
        this.$entryPoint = r9;
        this.$surfaceSessionId = str;
        this.$lsThreadType = r3;
        this.this$0 = r6;
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$context = context;
        this.$foaUserSession = fbUserSession2;
        this.$resultListener = n54;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public /* bridge */ /* synthetic */ Object invoke() throws 0Up {
        String strA0j;
        Context context;
        FbUserSession fbUserSession;
        ImagineCanvasParams imagineCanvasParamsA00;
        Function0 c1633L8a;
        if (this.$useIcebreakersOnMetaAIThread || this.$useIcebreakersOnFnfThread) {
            ImagineSource imagineSourceA00 = MSR.A00(this.$entryPoint);
            String str = this.$surfaceSessionId;
            if (str == null) {
                str = "";
            }
            4So r10 = this.$lsThreadType;
            5xj.A01(this.this$0);
            boolean zA1Y = 18k.A1Y(18l.A0N(this.$fbUserSession, 0), 36316856191298831L);
            ThreadKey threadKey = this.$threadKey;
            strA0j = threadKey != null ? 18m.A0j(threadKey) : null;
            5xj.A01(this.this$0);
            boolean zA1Y2 = 18k.A1Y(18l.A0N(this.$fbUserSession, 0), 36316856203750736L);
            String strA0f = 18l.A0f();
            MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC4229MHe.MISC, r10, null, strA0f, str, null, null, null, null, null, null, null, null, null);
            ImageAspectRatio imageAspectRatio = ImageAspectRatio.SQUARE;
            ImagineCanvasParams imagineCanvasParams = new ImagineCanvasParams(r10, imageAspectRatio, imageAspectRatio, null, imagineSourceA00, null, metaAILoggingParams, null, null, strA0f, str, null, strA0j, "", null, null, null, null, null, null, null, null, null, null, null, QJa.A00, 1.0f, 6, zA1Y, false, false, true, false, false, false, false, zA1Y2, false, false, false, false, false, false, true);
            context = this.$context;
            fbUserSession = this.$foaUserSession;
            FbUserSession fbUserSession2 = this.$fbUserSession;
            csz.A0q(fbUserSession2, 0);
            N4V n4v = new N4V(fbUserSession2);
            N54 n54 = this.$resultListener;
            L82 l82A01 = L82.A01(123);
            L82 l82A02 = L82.A01(124);
            HqC.A1D(0, 1, context, fbUserSession, n54);
            imagineCanvasParamsA00 = AbstractC5294Mlo.A00(imagineCanvasParams);
            C1612L7f c1612L7fA03 = C1612L7f.A03(n54, 126);
            C1612L7f c1612L7f = new C1612L7f(127);
            C1618L7l c1618L7lA04 = C1618L7l.A04(l82A01, 127);
            C1618L7l c1618L7lA05 = C1618L7l.A04(l82A02, 128);
            if (imagineCanvasParamsA00.A02 == 4So.A02 || imagineCanvasParamsA00.A0g) {
                AbstractC5301Mlw.A00(context, fbUserSession, imagineCanvasParamsA00, n4v, c1618L7lA04, c1618L7lA05, c1612L7fA03, c1612L7f);
            } else {
                c1633L8a = new C1633L8a(12, imagineCanvasParamsA00, n4v, fbUserSession, context, c1618L7lA05, c1618L7lA04, c1612L7fA03, c1612L7f);
                AbstractC5301Mlw.A03(context, fbUserSession, imagineCanvasParamsA00, c1633L8a);
            }
        } else {
            context = this.$context;
            fbUserSession = this.$foaUserSession;
            ImagineSource imagineSourceA01 = MSR.A00(this.$entryPoint);
            String str2 = this.$surfaceSessionId;
            if (str2 == null) {
                str2 = "";
            }
            4So r11 = this.$lsThreadType;
            5xj.A01(this.this$0);
            boolean zA1Y3 = 18k.A1Y(18l.A0N(this.$fbUserSession, 0), 36316856191298831L);
            ThreadKey threadKey2 = this.$threadKey;
            strA0j = threadKey2 != null ? 18m.A0j(threadKey2) : null;
            5xj.A01(this.this$0);
            boolean zA1Y4 = 18k.A1Y(18l.A0N(this.$fbUserSession, 0), 36316856203750736L);
            String strA0f2 = 18l.A0f();
            MetaAILoggingParams metaAILoggingParams2 = new MetaAILoggingParams(EnumC4229MHe.MISC, r11, null, strA0f2, str2, null, null, null, null, null, null, null, null, null);
            ImageAspectRatio imageAspectRatio2 = ImageAspectRatio.SQUARE;
            ImagineCanvasParams imagineCanvasParams2 = new ImagineCanvasParams(r11, imageAspectRatio2, imageAspectRatio2, null, imagineSourceA01, null, metaAILoggingParams2, null, null, strA0f2, str2, null, strA0j, null, null, null, null, null, null, null, null, null, null, null, null, QJa.A00, 1.0f, 6, zA1Y3, false, false, true, false, false, false, false, zA1Y4, false, false, false, false, false, false, true);
            FbUserSession fbUserSession3 = this.$foaUserSession;
            csz.A0q(fbUserSession3, 0);
            N4V n4v2 = new N4V(fbUserSession3);
            N54 n55 = this.$resultListener;
            L82 l82A03 = L82.A01(125);
            HqC.A1D(0, 1, context, fbUserSession, n55);
            imagineCanvasParamsA00 = AbstractC5294Mlo.A00(imagineCanvasParams2);
            C1612L7f c1612L7fA04 = C1612L7f.A03(n55, 128);
            C1612L7f c1612L7f2 = new C1612L7f(129);
            C1618L7l c1618L7lA06 = C1618L7l.A04(l82A03, 129);
            if (imagineCanvasParamsA00.A02 == 4So.A02) {
                AbstractC5301Mlw.A02(context, fbUserSession, imagineCanvasParamsA00, n4v2, c1618L7lA06, c1612L7fA04, c1612L7f2);
            } else {
                c1633L8a = new C6555NMd(6, context, fbUserSession, imagineCanvasParamsA00, n4v2, c1618L7lA06, c1612L7fA04, c1612L7f2);
                AbstractC5301Mlw.A03(context, fbUserSession, imagineCanvasParamsA00, c1633L8a);
            }
        }
        return Unit.INSTANCE;
    }
}
