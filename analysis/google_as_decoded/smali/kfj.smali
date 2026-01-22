.class public final synthetic Lkfj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkcp;


# instance fields
.field public final synthetic a:Lkfl;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lkfl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lkfj;->a:Lkfl;

    .line 5
    .line 6
    iput-object p2, p0, Lkfj;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    new-instance v0, Lkcs;

    .line 2
    .line 3
    invoke-direct {v0}, Lkcs;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/google/android/libraries/surveys/internal/view/SystemInfoDialogFragment;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/google/android/libraries/surveys/internal/view/SystemInfoDialogFragment;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Landroid/os/Bundle;

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-direct {v2, v3}, Landroid/os/Bundle;-><init>(I)V

    .line 15
    .line 16
    .line 17
    const-string v3, "EXTRA_ACCOUNT_NAME"

    .line 18
    .line 19
    iget-object v4, p0, Lkfj;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v2, v3, v4}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lkfj;->a:Lkfl;

    .line 25
    .line 26
    iget-object v3, p0, Lkfl;->e:Lkbo;

    .line 27
    .line 28
    iget-object v3, v3, Lkbo;->c:Lmwr;

    .line 29
    .line 30
    invoke-static {v3}, Lkcu;->b(Lmwr;)Landroid/os/Bundle;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "EXTRA_PSD_BUNDLE"

    .line 35
    .line 36
    invoke-virtual {v2, v4, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Lac;->aa(Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lkfl;->w:Lbd;

    .line 43
    .line 44
    const-string v3, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment"

    .line 45
    .line 46
    invoke-virtual {v1, v2, v3}, Lw;->o(Lbd;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Lbd;->aa()V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lkfl;->u:Landroid/app/Activity;

    .line 53
    .line 54
    invoke-static {v0, p0}, Lkgj;->g(Lkcs;Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    return-void
    .line 58
    .line 59
.end method
