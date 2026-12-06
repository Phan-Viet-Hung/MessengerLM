package X;

import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.ui.consumption.prompts.NotePromptResponseConsumptionActionSheetFragment;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mvy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5814Mvy implements InterfaceC6737NTf {
    public final int $t;
    public final Object A00;

    public C5814Mvy(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC6737NTf
    public void Ao0() {
        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment;
        switch (this.$t) {
            case 0:
                statusViewerBottomSheetFragment = (09m) this.A00;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4720MaY c4720MaY = (C4720MaY) this.A00;
                c4720MaY.A01();
                5KX r1 = c4720MaY.A07;
                if (r1.E4M()) {
                    c4720MaY.A01();
                    r1.FUk(C1785LFc.__redex_internal_original_name);
                    return;
                }
                return;
            default:
                statusViewerBottomSheetFragment = ((FriendStatusViewerDelegate) this.A00).A0L;
                if (statusViewerBottomSheetFragment == null) {
                    return;
                }
                break;
        }
        statusViewerBottomSheetFragment.A1O();
    }

    @Override // X.InterfaceC6737NTf
    public void Dqa() {
        if (2 - this.$t == 0) {
            C4720MaY c4720MaY = (C4720MaY) this.A00;
            c4720MaY.A02();
            c4720MaY.A01();
        }
    }

    @Override // X.InterfaceC6737NTf
    public void EJg(2bM r9, User user) {
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(user);
                C4672MYu c4672MYu = (C4672MYu) this.A00;
                if (!c4672MYu.A03.A02.equals(user.A18) && c4672MYu.A06.A06.A1o) {
                    C4672MYu.A00(c4672MYu, user);
                    break;
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(user);
                C4720MaY c4720MaY = (C4720MaY) this.A00;
                5KX r1 = c4720MaY.A07;
                if (r1.E4M()) {
                    c4720MaY.A01();
                    r1.FUk(C1785LFc.__redex_internal_original_name);
                }
                ((Uis) 190.A03(180827)).A00(c4720MaY.A00, c4720MaY.A06, (ThreadKey) null, user, C1785LFc.__redex_internal_original_name, (Function0) null, (Function0) null);
                break;
        }
    }

    @Override // X.InterfaceC6737NTf
    public void ELy() {
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                C4672MYu c4672MYu = (C4672MYu) this.A00;
                1G9.A07(new NI4(c4672MYu, null), c4672MYu.A02);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4720MaY c4720MaY = (C4720MaY) this.A00;
                Gq9 gq9 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey = c4720MaY.A0D.A05;
                if (threadKey == null) {
                    throw 001.A0Q("threadKey required");
                }
                NotePromptResponse notePromptResponse = c4720MaY.A0C;
                InterfaceC6737NTf interfaceC6737NTf = c4720MaY.A0F;
                csz.A0o(notePromptResponse);
                csz.A0f(interfaceC6737NTf);
                NotePromptResponseConsumptionActionSheetFragment notePromptResponseConsumptionActionSheetFragment = new NotePromptResponseConsumptionActionSheetFragment();
                Bundle bundleA06 = 001.A06();
                0Da.A02(bundleA06, threadKey, "thread_key");
                0Da.A02(bundleA06, notePromptResponse, "note_prompt_response");
                notePromptResponseConsumptionActionSheetFragment.setArguments(bundleA06);
                notePromptResponseConsumptionActionSheetFragment.A00 = interfaceC6737NTf;
                0YG r2 = 18l.A0E(c4720MaY.A05);
                if (r2.A0a("NotePromptResponseConsumptionActionSheetFragment") == null && 08o.A01(r2)) {
                    notePromptResponseConsumptionActionSheetFragment.A1L(r2, "NotePromptResponseConsumptionActionSheetFragment");
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // X.InterfaceC6737NTf
    public void ELz() {
    }

    @Override // X.InterfaceC6737NTf
    public void Ect() {
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                5KX r1 = ((C4672MYu) this.A00).A04;
                if (r1.E4M()) {
                    r1.FUk("PromptConsumptionFragment");
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Ao0();
                break;
        }
    }

    @Override // X.InterfaceC6737NTf
    public /* synthetic */ void Er0() {
    }

    @Override // X.InterfaceC6737NTf
    public /* synthetic */ void Er1() {
    }
}
