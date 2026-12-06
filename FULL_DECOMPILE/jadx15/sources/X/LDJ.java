package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDJ extends ViewModel {
    public final LiveData A00;
    public final MutableLiveData A01;
    public final MutableLiveData A02;
    public final MutableLiveData A03;
    public final 19I A04 = 19H.A00(98856);
    public final LiveData A05;
    public final LiveData A06;

    public LDJ() {
        MutableLiveData mutableLiveData = new MutableLiveData(ImmutableList.of());
        this.A02 = mutableLiveData;
        this.A05 = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData(ImmutableList.of());
        this.A03 = mutableLiveData2;
        this.A06 = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData(001.A0L());
        this.A01 = mutableLiveData3;
        this.A00 = mutableLiveData3;
    }

    public final void A00(NotesAudienceControlType notesAudienceControlType, ImmutableSet immutableSet) {
        if (immutableSet != null) {
            Fv6.A0E(this.A04).A00(this.A03, immutableSet.asList());
        }
        boolean z = false;
        if (notesAudienceControlType != NotesAudienceControlType.CUSTOM || immutableSet == null || !immutableSet.isEmpty()) {
            ImmutableCollection immutableCollection = (ImmutableCollection) this.A05.getValue();
            if (!csz.areEqual(immutableCollection != null ? QJb.A1Z(immutableCollection) : null, immutableSet != null ? QJb.A1Z(immutableSet) : null)) {
                z = true;
            }
        }
        Fv6.A0E(this.A04).A00(this.A01, Boolean.valueOf(z));
    }
}
