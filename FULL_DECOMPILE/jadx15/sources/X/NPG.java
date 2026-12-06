package X;

import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPG extends Vuw implements fum {
    public final /* synthetic */ 1PS $c;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isTertiaryView;
    public final /* synthetic */ MQR $navBarConfig;
    public final /* synthetic */ 82C $navbarExperimentHelper;
    public final /* synthetic */ String $surfaceName;
    public final /* synthetic */ MDH $titleLayout;
    public final /* synthetic */ WeakReference $contentFragmentRef = null;
    public final /* synthetic */ boolean $shouldShowSlidingPanelEntryButton = false;
    public final /* synthetic */ Runnable $sidePanelEntryPointClickHandler = null;
    public final /* synthetic */ Integer $tooltipAction = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPG(FbUserSession fbUserSession, 1PS r4, 82C r5, MDH mdh, MQR mqr, String str, boolean z) {
        super(2);
        this.$titleLayout = mdh;
        this.$c = r4;
        this.$fbUserSession = fbUserSession;
        this.$navBarConfig = mqr;
        this.$isTertiaryView = z;
        this.$surfaceName = str;
        this.$navbarExperimentHelper = r5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        csz.A0n(obj);
        1PS r2 = this.$c;
        FbUserSession fbUserSession = this.$fbUserSession;
        MQR mqr = this.$navBarConfig;
        WeakReference weakReference = this.$contentFragmentRef;
        boolean z = this.$isTertiaryView;
        String str = this.$surfaceName;
        boolean z2 = this.$shouldShowSlidingPanelEntryButton;
        Runnable runnable = this.$sidePanelEntryPointClickHandler;
        Integer num = this.$tooltipAction;
        82C r3 = this.$navbarExperimentHelper;
        MDH mdh = this.$titleLayout;
        return C5320MmP.A02(fbUserSession, r2, r3, mdh, mqr, num, runnable, str, weakReference, L89.A00(r2, mdh, obj, 51), z, z2);
    }
}
