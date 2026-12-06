package X;

import android.view.MenuItem;

/* JADX INFO: renamed from: X.Mpo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MenuItemOnMenuItemClickListenerC5433Mpo implements MenuItem.OnMenuItemClickListener {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        csz.A0n(menuItem);
        Uut uut = ((LG7) menuItem).A00;
        if (uut == null) {
            return true;
        }
        uut.A05();
        return true;
    }
}
