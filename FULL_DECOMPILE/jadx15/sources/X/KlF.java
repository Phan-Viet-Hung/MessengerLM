package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.user.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KlF extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlF(Context context, FbUserSession fbUserSession, InterfaceC0670Knj interfaceC0670Knj, InterfaceC0778KpT interfaceC0778KpT, InterfaceC0797Kpm interfaceC0797Kpm, User user, int i) {
        super(0);
        this.$t = i;
        this.A04 = interfaceC0778KpT;
        if (i != 0) {
            this.A02 = interfaceC0797Kpm;
            this.A03 = fbUserSession;
            this.A01 = context;
            this.A05 = user;
            this.A00 = interfaceC0670Knj;
        } else {
            this.A03 = fbUserSession;
            this.A01 = context;
            this.A05 = user;
            this.A00 = interfaceC0670Knj;
            this.A02 = interfaceC0797Kpm;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                InterfaceC0778KpT interfaceC0778KpT = (InterfaceC0778KpT) this.A04;
                if (interfaceC0778KpT != null) {
                    interfaceC0778KpT.FEX(false);
                }
                if (interfaceC0778KpT != null) {
                    interfaceC0778KpT.EgT(1BH.A03);
                }
                HCs.A01((FbUserSession) this.A03, 1BH.A03, (User) this.A05);
                InterfaceC0670Knj interfaceC0670Knj = (InterfaceC0670Knj) this.A00;
                if (interfaceC0670Knj != null) {
                    interfaceC0670Knj.EMj(true);
                }
                InterfaceC0797Kpm interfaceC0797Kpm = (InterfaceC0797Kpm) this.A02;
                if (interfaceC0797Kpm != null) {
                    interfaceC0797Kpm.ERl();
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                InterfaceC0778KpT interfaceC0778KpT2 = (InterfaceC0778KpT) this.A04;
                if (interfaceC0778KpT2 != null) {
                    interfaceC0778KpT2.FEX(false);
                }
                InterfaceC0797Kpm interfaceC0797Kpm2 = (InterfaceC0797Kpm) this.A02;
                if (interfaceC0797Kpm2 != null) {
                    interfaceC0797Kpm2.EgL();
                }
                if (interfaceC0778KpT2 != null) {
                    interfaceC0778KpT2.EgT(1BH.A05);
                }
                HCs.A01((FbUserSession) this.A03, 1BH.A05, (User) this.A05);
                InterfaceC0670Knj interfaceC0670Knj2 = (InterfaceC0670Knj) this.A00;
                if (interfaceC0670Knj2 != null) {
                    interfaceC0670Knj2.EMj(true);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                View view = (View) this.A04;
                Fragment fragmentA02 = null;
                if (view != null) {
                    try {
                        fragmentA02 = 0YG.A02(view);
                        break;
                    } catch (IllegalStateException unused) {
                    }
                }
                InterfaceC0780KpV interfaceC0780KpV = (InterfaceC0780KpV) this.A02;
                JUh jUh = (JUh) this.A05;
                if (fragmentA02 == null) {
                    FbUserSession fbUserSession = jUh.A00;
                    5KX r8 = (5KX) this.A00;
                    interfaceC0780KpV.E8K(null, ((NoteViewerDataModel) this.A03).A02, MsgrNoteEntryPoint.A0C, fbUserSession, r8, null, null);
                } else {
                    FbUserSession fbUserSession2 = jUh.A00;
                    interfaceC0780KpV.E8J(fragmentA02, null, ((NoteViewerDataModel) this.A03).A02, MsgrNoteEntryPoint.A0C, fbUserSession2, null, HqM.A01(this.A01, jUh, 100), new L7B(88));
                }
                break;
            default:
                return null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KlF(Context context, View view, 5KX r4, JUh jUh, NoteViewerDataModel noteViewerDataModel, InterfaceC0780KpV interfaceC0780KpV) {
        super(0);
        this.$t = 2;
        this.A04 = view;
        this.A02 = interfaceC0780KpV;
        this.A05 = jUh;
        this.A03 = noteViewerDataModel;
        this.A00 = r4;
        this.A01 = context;
    }
}
