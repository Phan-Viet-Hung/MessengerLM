package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.notify.opener.NoteNotificationOpener;
import com.facebook.rp.platform.ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videorender.gen.VideoRenderItem;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.facebook.user.model.User;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.webrtc.EglBase;
import org.webrtc.RendererCommon;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlA extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlA(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        super(0);
        this.$t = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A01 = obj4;
        this.A06 = obj;
        this.A00 = obj5;
        this.A04 = obj6;
        this.A05 = obj7;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                YpR ypR = (YpR) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                ypR.A05(8eU.A03, fbUserSession);
                ((HrG) this.A01).A00((View) this.A06, (View) null, (View) null, fbUserSession, (MigColorScheme) this.A00, Hqg.A00(fbUserSession, this.A05, ypR, 15));
                4HW.A1R(this.A04);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                NoteNotificationOpener noteNotificationOpener = (NoteNotificationOpener) this.A06;
                C5070MgS c5070MgS = (C5070MgS) 19I.A0F(noteNotificationOpener.A0I);
                NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) this.A03;
                Note note = noteWithUserInfo.A00;
                User user = noteWithUserInfo.A01;
                FragmentActivity fragmentActivity = (FragmentActivity) this.A00;
                0YG r5 = 18k.A0N(fragmentActivity);
                8eU r6 = (8eU) this.A02;
                Function0 function0 = (Function0) this.A05;
                5KX r0 = (5KX) this.A01;
                UAF uaf = (UAF) this.A04;
                c5070MgS.A01(r5, r6, uaf, null, note, null, null, user, function0, null, null, new Km9(fragmentActivity, r6, uaf, r0, noteNotificationOpener, function0));
                break;
            default:
                1G5 r7 = (1G5) this.A05;
                SurfaceViewVideoViewController surfaceViewVideoViewController = (SurfaceViewVideoViewController) this.A06;
                String str = surfaceViewVideoViewController.A09;
                if (str == null) {
                    throw 001.A0Q("Required value was null.");
                }
                r7.element = str;
                ((1xf) this.A02).element = true;
                surfaceViewVideoViewController.A09().init((EglBase.Context) this.A04, (RendererCommon.RendererEvents) null);
                Object obj = r7.element;
                if (obj == null) {
                    throw 001.A0Q("Required value was null.");
                }
                VideoRenderSurface videoRenderSurface = (VideoRenderSurface) 18k.A0q(surfaceViewVideoViewController.A0C);
                StreamInfo streamInfo = new StreamInfo(surfaceViewVideoViewController.A00, (String) null);
                WeakReference weakReferenceA10 = 18k.A10(surfaceViewVideoViewController);
                0J1 r1 = surfaceViewVideoViewController.A04;
                IqZ iqZ = surfaceViewVideoViewController.A06;
                csz.A0q(r1, 1);
                csz.A0f(iqZ);
                TyZ tyZ = new TyZ();
                tyZ.A02 = weakReferenceA10;
                tyZ.A00 = r1;
                tyZ.A01 = iqZ;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                videoRenderSurface.addRenderItem(new VideoRenderItem(streamInfo, tyZ, (String) obj, 3));
                ((1xf) this.A01).element = true;
                if (surfaceViewVideoViewController.A06.A01) {
                    surfaceViewVideoViewController.A09().addFrameDrawnListener(c89.A00);
                }
                surfaceViewVideoViewController.A09().addOnLayoutChangeListener(surfaceViewVideoViewController.A03);
                ((1xf) this.A00).element = true;
                surfaceViewVideoViewController.A08 = 0Rv.A0C;
                ((1xf) this.A03).element = true;
                break;
                break;
        }
        return Unit.INSTANCE;
    }
}
