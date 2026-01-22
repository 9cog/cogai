.class public final Lcom/google/android/apps/miphone/aiai/common/settings/service/SettingsService;
.super Lele;
.source "PG"

# interfaces
.implements Lokh;


# instance fields
.field public a:Lnco;

.field private final synthetic b:Lokh;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lele;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lefh;->a:Loms;

    .line 5
    .line 6
    sget-object v0, Lefh;->i:Lold;

    .line 7
    .line 8
    invoke-static {v0}, Logy;->U(Loeo;)Lokh;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/service/SettingsService;->b:Lokh;

    .line 13
    .line 14
    return-void
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final bJ()Loeo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/settings/service/SettingsService;->b:Lokh;

    .line 2
    .line 3
    check-cast p0, Loqt;

    .line 4
    .line 5
    iget-object p0, p0, Loqt;->a:Loeo;

    .line 6
    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    .line 1
    const-string v0, "intent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/common/settings/service/SettingsService;->a:Lnco;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    const-string p1, "settingsServiceStub"

    .line 11
    .line 12
    invoke-static {p1}, Logo;->h(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    :cond_0
    invoke-interface {p1}, Lnco;->a()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lelp;

    .line 21
    .line 22
    iput-object p0, p1, Lelp;->a:Lokh;

    .line 23
    .line 24
    return-object p1
    .line 25
.end method

.method public final onDestroy()V
    .locals 0

    .line 1
    invoke-super {p0}, Lele;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Logy;->W(Lokh;)V

    .line 5
    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
