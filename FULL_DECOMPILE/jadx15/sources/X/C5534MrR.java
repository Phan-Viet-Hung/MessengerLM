package X;

import android.content.Context;
import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MrR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5534MrR implements InterfaceC6734NTc {
    public static final Set A03 = QJZ.A00;
    public InterfaceC6734NTc A00;
    public java.util.Map A01;
    public java.util.Map A02;

    public static final LEc A00(Boolean bool, Boolean bool2, Long l, Function0 function0) {
        java.util.Map mapA0M = 4NS.A0M(new 02y[]{02y.A00("creation_enabled", bool), 02y.A00(4HV.A00(303), (Object) null), 02y.A00(4HV.A00(665), (Object) null), 02y.A00("is_tab_experience", (Object) null), 02y.A00("logging_callback", (Object) null), 02y.A00(4HV.A00(328), l), 02y.A00(4HV.A00(728), function0 != null ? new T06(new YK5(function0, 139)) : null), 02y.A00("msg_message_send_entry_point", (Object) null), 02y.A00("msg_show_bloks_header", bool2), 02y.A00("video_call_enabled", (Object) null)});
        LEc lEc = new LEc();
        lEc.A02.putAll(mapA0M);
        lEc.A00 = Fv3.A0y(0);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lEc;
    }

    @Override // X.InterfaceC6734NTc
    public java.util.Map As6() {
        return this.A00.As6();
    }

    @Override // X.InterfaceC6734NTc
    public java.util.Map BHF() {
        return this.A01;
    }

    @Override // X.InterfaceC6734NTc
    public String BSK() {
        return null;
    }

    @Override // X.InterfaceC6734NTc
    public void Dsw(SsJ ssJ, ViM[] viMArr) {
        csz.A0n(viMArr);
        csz.A0o(ssJ);
        this.A00.Dsw(ssJ, (ViM[]) Arrays.copyOf(viMArr, viMArr.length));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6734NTc
    public void FIM(Context context, SsJ ssJ, ViM... viMArr) throws 0S4 {
        throw 0S4.createAndThrow();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.InterfaceC6734NTc
    public void FIN(Context context, SsJ ssJ, VjZ vjZ, ViM[] viMArr) throws 0S4 {
        throw 0S4.createAndThrow();
    }

    @Override // X.InterfaceC6734NTc
    public void FMT(SsJ ssJ, VjZ vjZ, ViM[] viMArr, boolean z, boolean z2) {
        csz.A0n(viMArr);
        csz.A0f(ssJ);
        this.A00.FMT(ssJ, vjZ, (ViM[]) Arrays.copyOf(viMArr, viMArr.length), z, z2);
    }

    @Override // X.InterfaceC6734NTc
    public void FOc(Context context, SsJ ssJ, ViM... viMArr) {
        18m.A1A(context, ssJ, viMArr);
        this.A00.FOc(context, ssJ, (ViM[]) Arrays.copyOf(viMArr, viMArr.length));
    }
}
