package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.user.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.NNv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6598NNv extends Vuw implements Function1 {
    public final /* synthetic */ MigColorScheme $colorScheme;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ GIFMetadata $legacyGifData;
    public final /* synthetic */ 1Jx $muteControl;
    public final /* synthetic */ Function1 $onElementClicked;
    public final /* synthetic */ Function0 $onMusicControlClick;
    public final /* synthetic */ Function0 $onMusicPlaybackTapOverride;
    public final /* synthetic */ String $profileImageUri;
    public final /* synthetic */ boolean $shouldAutoplayMusic;
    public final /* synthetic */ C2518LdT $statusBubbleUiModel;
    public final /* synthetic */ User $user;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6598NNv(FbUserSession fbUserSession, 1Jx r3, MigColorScheme migColorScheme, GIFMetadata gIFMetadata, C2518LdT c2518LdT, User user, String str, Function0 function0, Function0 function1, Function1 function2, boolean z) {
        super(1);
        this.$legacyGifData = gIFMetadata;
        this.$fbUserSession = fbUserSession;
        this.$colorScheme = migColorScheme;
        this.$user = user;
        this.$onMusicPlaybackTapOverride = function0;
        this.$shouldAutoplayMusic = z;
        this.$statusBubbleUiModel = c2518LdT;
        this.$profileImageUri = str;
        this.$onElementClicked = function2;
        this.$onMusicControlClick = function1;
        this.$muteControl = r3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        Gaf c3620Lw1;
        2J3 r1 = (2J3) obj;
        csz.A0q(r1, 0);
        GIFMetadata gIFMetadata = this.$legacyGifData;
        if (gIFMetadata != null) {
            str = null;
            c3620Lw1 = new Gaf(this.$fbUserSession, (1Jx) null, this.$colorScheme, gIFMetadata, (InterfaceC6737NTf) null, (InterfaceC6744NTn) null, this.$user, Integer.valueOf(7Bs.A0D(r1.A00.A0B).heightPixels), 2ZT.A0I(r1, 2132033208));
        } else {
            Function0 function0 = this.$onMusicPlaybackTapOverride;
            Boolean boolValueOf = function0 != null ? Boolean.valueOf(this.$shouldAutoplayMusic) : null;
            FbUserSession fbUserSession = this.$fbUserSession;
            MigColorScheme migColorScheme = this.$colorScheme;
            User user = this.$user;
            C2518LdT c2518LdT = this.$statusBubbleUiModel;
            String str2 = this.$profileImageUri;
            boolean z = this.$shouldAutoplayMusic;
            Function1 function1 = this.$onElementClicked;
            Function0 function2 = this.$onMusicControlClick;
            str = null;
            4NT r16 = 4NS.A0N();
            c3620Lw1 = new C3620Lw1(fbUserSession, migColorScheme, c2518LdT, null, user, boolValueOf, str2, r16, r16, L7B.A06(37), L7B.A06(38), null, null, function2, function0, null, null, null, L82.A01(14), L82.A01(15), function1, null, null, null, NPT.A01(20), NPT.A01(21), null, null, null, null, 1.0f, z, false, true, false, false);
        }
        List list = r1.A01;
        Fv4.A1E(c3620Lw1, r1, str, list);
        if (this.$muteControl != null) {
            String str3 = str;
            String str4 = str;
            String str5 = str;
            String str6 = str;
            String str7 = str;
            Fv4.A1E(new 2IP(2QL.A0P(AbstractC1600L6t.A0S(), str, str3, str4, str5, Fv6.A0u(-10), Fv8.A0o(), str6, str7), str3, str4, str5, str, str, str6, str7, ANS.A0v(this.$muteControl), false), r1, str, list);
        }
        return Unit.INSTANCE;
    }
}
