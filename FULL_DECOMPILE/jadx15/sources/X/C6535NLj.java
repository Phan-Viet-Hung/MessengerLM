package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.navigation.statusbar.StatusBarUtil;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NLj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6535NLj extends Vuw implements Function0 {
    public final /* synthetic */ String $bottomSheetSessionId;
    public final /* synthetic */ 5Hh $canEnqueueComposerEvent;
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ FragmentActivity $context;
    public final /* synthetic */ String $creationSessionId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ long $threadId;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ String $threadType;
    public final /* synthetic */ View $view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6535NLj(View view, FragmentActivity fragmentActivity, FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, 5Hh r7, String str, String str2, String str3, long j) {
        super(0);
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$threadId = j;
        this.$threadType = str;
        this.$creationSessionId = str2;
        this.$bottomSheetSessionId = str3;
        this.$context = fragmentActivity;
        this.$view = view;
        this.$colorScheme = migColorScheme;
        this.$canEnqueueComposerEvent = r7;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        NNJ nnj;
        boolean zA1Y = 18k.A1Y(18l.A0M(this.$fbUserSession), 72340898677333371L);
        ThreadKey threadKey = this.$threadKey;
        if (threadKey.A1b() && !threadKey.A1L() && C5340Mmk.A06(this.$fbUserSession)) {
            nnj = new NNJ(0, this.$threadId, this.$context, this.$fbUserSession, zA1Y);
        } else {
            nnj = null;
        }
        FbUserSession fbUserSession = this.$fbUserSession;
        Integer num = 0Rv.A01;
        long j = this.$threadId;
        String strValueOf = String.valueOf(j);
        String str = this.$threadType;
        boolean zA1L = this.$threadKey.A1L();
        String str2 = this.$creationSessionId;
        String str3 = this.$bottomSheetSessionId;
        C6158N4l c6158N4l = new C6158N4l(fbUserSession, j);
        csz.A0n(fbUserSession);
        csz.A0g(str);
        csz.A0i(str2);
        csz.A0j(str3);
        M9B m9b = new M9B(fbUserSession, 0Rv.A00, 16);
        m9b.A00 = fbUserSession;
        m9b.A02 = num;
        m9b.A05 = strValueOf;
        m9b.A06 = str;
        m9b.A08 = zA1L;
        m9b.A04 = str2;
        m9b.A03 = str3;
        m9b.A01 = c6158N4l;
        m9b.A07 = nnj;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (18k.A1Y(AbstractC1600L6t.A0V(this.$fbUserSession), 72340898673728880L)) {
            AbstractC5005MfE.A00(this.$fbUserSession, m9b, this.$creationSessionId);
        }
        int iA01 = (int) (StatusBarUtil.A01(18l.A0A(this.$context), this.$context.getWindow()) / 18m.A00(this.$context));
        FragmentActivity fragmentActivity = this.$context;
        N59 n59 = new N59(this.$view, fragmentActivity, this.$fbUserSession, this.$threadKey, this.$colorScheme, this.$canEnqueueComposerEvent, m9b, this.$threadId);
        csz.A0n(fragmentActivity);
        CdsBottomSheetTopSpan.Dp dp = new CdsBottomSheetTopSpan.Dp();
        dp.A00 = iA01;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC4958MeS.A00(fragmentActivity, fragmentActivity, dp, null, null, n59, m9b, 18j.A00(1206), true);
        return Unit.INSTANCE;
    }
}
