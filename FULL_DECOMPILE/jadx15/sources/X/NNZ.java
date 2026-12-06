package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.meta.metaai.shared.litho.ui.coreux.imagine.SharedVideoActionHandler;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNZ extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNZ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        super(1);
        this.$t = i;
        this.A04 = obj;
        this.A03 = obj2;
        this.A05 = str;
        this.A01 = obj4;
        this.A02 = obj3;
        this.A00 = obj5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                0dB r3 = (0dB) obj;
                r3.A0B((EnumC4218MGt) this.A04, "current_surface");
                r3.A0B(EnumC4230MHf.SAVE_BUTTON_CLICK, "event");
                r3.A0B((3X9) this.A03, "ref");
                r3.A0F("creation_session_id", this.A05);
                Number number = (Number) this.A01;
                r3.A0E("num_of_close_friends", number != null ? 18m.A0d(number) : null);
                r3.A0B((adu) this.A02, "reason");
                Number number2 = (Number) this.A00;
                r3.A0E("currently_selected_close_friends_count", number2 != null ? 18m.A0d(number2) : null);
                return r3;
            case TonePalette.NEUTRAL /* 1 */:
                TkZ tkZ = (TkZ) this.A04;
                PlayerOrigin playerOrigin = TkZ.A0n;
                Function0 function0 = tkZ.A0I;
                if (function0 != null) {
                    function0.invoke();
                }
                Fv3.A1X(this.A02);
                ((2Vu) this.A03).A02(this.A05);
                C6608NOf.A02((2Vu) this.A00, 74);
                C6608NOf.A02((2Vu) this.A01, 75);
                break;
            default:
                C3586LvT c3586LvT = (C3586LvT) this.A04;
                String str = this.A05;
                fum fumVar = (fum) this.A03;
                Object obj2 = this.A01;
                Object obj3 = this.A00;
                Object obj4 = this.A02;
                java.util.Map map = C3586LvT.A04;
                if (str != null) {
                    fumVar.invoke(18l.A0X(), (Object) null);
                    Iterator itA0i = Fv9.A0i(InterfaceC7026Nbv.class, c3586LvT.A02);
                    while (itA0i.hasNext()) {
                        java.util.Map.Entry entryA1A = 001.A1A(itA0i);
                        5wd r0 = Fv3.A15(entryA1A);
                        Object value = entryA1A.getValue();
                        if (Fv4.A1b(InterfaceC7026Nbv.class, r0)) {
                            SharedVideoActionHandler sharedVideoActionHandler = (InterfaceC7026Nbv) (value instanceof InterfaceC7026Nbv ? value : null);
                            if (sharedVideoActionHandler != null) {
                                String str2 = c3586LvT.A00.A07;
                                if (str2 == null) {
                                    str2 = "video/mp4";
                                }
                                C6612NOj c6612NOjA03 = C6612NOj.A03(fumVar, 126);
                                FfP ffP = new FfP(17, sharedVideoActionHandler, obj3, obj4, fumVar, obj2);
                                SharedVideoActionHandler sharedVideoActionHandler2 = sharedVideoActionHandler;
                                csz.A0o(str2);
                                1G9.A06(sharedVideoActionHandler2.A03, new FbH(c6612NOjA03, sharedVideoActionHandler2, ffP, str2, str, (5Bx) null, 9), sharedVideoActionHandler2.A05);
                            }
                            break;
                        }
                    }
                } else {
                    fumVar.invoke(-2, (Object) null);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
