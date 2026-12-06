package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.repository.NotesRepository;
import com.facebook.presence.status.data.model.StatusElementModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.L7z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1632L7z {
    public FbUserSession A00;
    public 0MK A01;
    public 0MK A02;
    public 0MK A03;

    public final IqC A00(String str) {
        Long lA1T;
        List listA00;
        List list;
        if (str != null) {
            FbUserSessionImpl fbUserSessionImpl = this.A00;
            if (!str.equals(fbUserSessionImpl.A02) && (lA1T = Skh.A1T(str, 10)) != null) {
                Object objDRE = this.A02.DRE();
                csz.A0a(objDRE);
                Note noteCQr = ((NotesRepository) objDRE).CQr(lA1T);
                if (noteCQr != null && noteCQr.A06((0qG) 18k.A0n(this.A01)) && (noteCQr.A0Z || (noteCQr.A0W && (list = noteCQr.A0Q) != null && !list.isEmpty()))) {
                    List list2 = noteCQr.A0Q;
                    if (list2 == null) {
                        QJa qJa = noteCQr.A0R;
                        if (qJa == null) {
                            qJa = QJa.A00;
                        }
                        if ((qJa instanceof Collection) && qJa.isEmpty()) {
                            return null;
                        }
                        Iterator it = qJa.iterator();
                        while (it.hasNext()) {
                            StatusElementModel.StatusActivityElementModel statusActivityElementModelA0X = AbstractC1600L6t.A0X(it);
                            if (statusActivityElementModelA0X instanceof StatusElementModel.StatusActivityElementModel) {
                                StatusElementModel.StatusActivityElementModel statusActivityElementModel = statusActivityElementModelA0X;
                                if (statusActivityElementModel.A03 == null) {
                                    String str2 = statusActivityElementModel.A07;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    B1W b1wA01 = 19A.A01(str2, Dhg.A0x("[\\p{So}\\p{Sk}\\p{Sc}\\p{Sm}\\p{Cn}]"));
                                    if (b1wA01 != null) {
                                        b1wA01.A00();
                                    }
                                }
                            }
                        }
                    } else if (!ANR.A1Y(list2)) {
                        return null;
                    }
                    2OW r0 = (2OW) 18k.A0n(this.A03);
                    csz.A0n(fbUserSessionImpl);
                    if (!r0.A08(fbUserSessionImpl) || !18k.A1Y(1B2.A06(), 72342522185264620L) || (listA00 = MSE.A00(fbUserSessionImpl, noteCQr)) == null) {
                        break;
                        break;
                        break;
                    }
                    return new IqC(noteCQr, listA00, ((2OW) 18k.A0n(this.A03)).A0C(fbUserSessionImpl));
                }
            }
        }
        return null;
    }
}
