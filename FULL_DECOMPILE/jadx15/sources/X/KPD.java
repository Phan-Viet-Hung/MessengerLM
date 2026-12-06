package X;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromchatmenuitem.RemoveMemberFromChatMenuItemImplementation;
import java.util.ListIterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KPD implements InterfaceC0754Kp5 {
    public final /* synthetic */ RemoveMemberFromChatMenuItemImplementation A00;

    public KPD(RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation) {
        this.A00 = removeMemberFromChatMenuItemImplementation;
    }

    @Override // X.InterfaceC0754Kp5
    public void F53(ServiceException serviceException) {
        RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation = this.A00;
        String localizedMessage = serviceException.getLocalizedMessage();
        1PS r2 = removeMemberFromChatMenuItemImplementation.A05;
        7hV r3 = (7hV) 18n.A0Q(r2.A0B, 147987);
        Resources resourcesA04 = r2.A04();
        csz.A0n(resourcesA04);
        K1g k1g = new K1g(resourcesA04);
        k1g.A05 = resourcesA04.getString(2132024443);
        if (localizedMessage == null) {
            localizedMessage = 18l.A0i(resourcesA04, 2132024435);
        }
        k1g.A04 = localizedMessage;
        k1g.A02 = K7S.A00;
        r3.A03(new K4g(k1g));
    }

    @Override // X.InterfaceC0754Kp5
    public void FA4() {
        Object objPrevious;
        RemoveMemberFromChatMenuItemImplementation removeMemberFromChatMenuItemImplementation = this.A00;
        removeMemberFromChatMenuItemImplementation.A07.EZf("remove_from_chat_success");
        ListIterator listIteratorA0s = HqE.A0s(removeMemberFromChatMenuItemImplementation.A03);
        do {
            if (!listIteratorA0s.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIteratorA0s.previous();
        } while (((Fragment) objPrevious).getActivity() == null);
        Fragment fragment = (Fragment) objPrevious;
        if (fragment != null) {
            HqD.A0Q().A02(fragment.requireActivity(), removeMemberFromChatMenuItemImplementation.A08, 4HW.A0x(removeMemberFromChatMenuItemImplementation.A02, removeMemberFromChatMenuItemImplementation.A09.A0b.firstName, 2132036288), false);
        }
    }
}
