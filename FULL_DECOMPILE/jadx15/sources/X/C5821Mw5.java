package X;

import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.ui.creation.prompts.NotePromptResponseCreationController$creationListener$1$onShareButtonClicked$$inlined$CoroutineExceptionHandler$1;
import java.util.List;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mw5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5821Mw5 implements InterfaceC6744NTn {
    public final /* synthetic */ C4673MYv A00;

    public C5821Mw5(C4673MYv c4673MYv) {
        this.A00 = c4673MYv;
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void EPa() {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void ESd() {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void ETD() {
    }

    @Override // X.InterfaceC6744NTn
    public void EUD() {
        C4673MYv.A00(null, this.A00);
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void EX6(InterfaceC6665NQk interfaceC6665NQk) {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void Eb5(C2408LbV c2408LbV) {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ boolean EbK(String str) {
        return false;
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void Ega() {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void EqK() {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void Eqy() {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void Eqz(NotePresentation notePresentation) {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void Ey7() {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void F4Z(List list) {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void F4a() {
    }

    @Override // X.InterfaceC6744NTn
    public void F5Y() {
        C4673MYv c4673MYv = this.A00;
        String str = c4673MYv.A09;
        if (str != null) {
            String strValueOf = String.valueOf(c4673MYv.A07.A03);
            C2377Lb0 c2377Lb0 = new C2377Lb0();
            c2377Lb0.A00 = strValueOf;
            c2377Lb0.A01 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            1G9.A06(new NotePromptResponseCreationController$creationListener$1$onShareButtonClicked$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key), new NIB(c2377Lb0, c4673MYv, (5Bx) null, 69), LifecycleOwnerKt.getLifecycleScope(c4673MYv.A02));
        }
    }

    @Override // X.InterfaceC6744NTn
    public void FB8(String str) {
        this.A00.A09 = str;
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void FBI(int i, int i2) {
    }

    @Override // X.InterfaceC6744NTn
    public /* synthetic */ void FEz(String str, String str2) {
    }
}
