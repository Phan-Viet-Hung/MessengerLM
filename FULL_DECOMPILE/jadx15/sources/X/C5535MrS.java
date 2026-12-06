package X;

import android.content.Context;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: renamed from: X.MrS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5535MrS implements InterfaceC6734NTc {
    public static final Set A03 = QJZ.A00;
    public final java.util.Map A00;
    public final java.util.Map A01;
    public final InterfaceC6734NTc A02;

    public C5535MrS(Boolean bool, java.util.Map map, java.util.Map map2, long j) {
        this.A00 = map;
        this.A01 = map2;
        this.A02 = new V2k(bool, (Integer) null, 4HV.A00(1217), (String) null, (String) null, map, map2, 719983200, j, true);
    }

    @Override // X.InterfaceC6734NTc
    public java.util.Map As6() {
        return this.A02.As6();
    }

    @Override // X.InterfaceC6734NTc
    public java.util.Map BHF() {
        return this.A00;
    }

    @Override // X.InterfaceC6734NTc
    public String BSK() {
        return null;
    }

    @Override // X.InterfaceC6734NTc
    public void Dsw(SsJ ssJ, ViM[] viMArr) {
        csz.A0n(viMArr);
        csz.A0o(ssJ);
        this.A02.Dsw(ssJ, (ViM[]) Arrays.copyOf(viMArr, viMArr.length));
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
        this.A02.FMT(ssJ, vjZ, (ViM[]) Arrays.copyOf(viMArr, viMArr.length), z, z2);
    }

    @Override // X.InterfaceC6734NTc
    public void FOc(Context context, SsJ ssJ, ViM... viMArr) {
        18m.A1A(context, ssJ, viMArr);
        this.A02.FOc(context, ssJ, (ViM[]) Arrays.copyOf(viMArr, viMArr.length));
    }
}
