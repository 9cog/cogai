.class public Lh9/a;
.super Lh9/b;
.source "SourceFile"


# instance fields
.field public g0:Ljava/lang/String;

.field public h0:Ljava/lang/String;

.field public i0:Z

.field public j0:Ljava/lang/Boolean;

.field public k0:Lme/carda/awesome_notifications/core/enumerators/k;

.field public l0:Lme/carda/awesome_notifications/core/enumerators/k;

.field public m0:Ljava/util/Calendar;

.field public n0:Ljava/util/Calendar;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lh9/b;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lh9/a;->i0:Z

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lh9/a;->j0:Ljava/lang/Boolean;

    return-void
.end method

.method public constructor <init>(Lg9/g;Landroid/content/Intent;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Lh9/b;-><init>(Lg9/g;Landroid/content/Intent;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lh9/a;->i0:Z

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object p1, p0, Lh9/a;->j0:Ljava/lang/Boolean;

    const-string p1, "isAuthenticationRequired"

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Lh9/a;->j0:Ljava/lang/Boolean;

    iget-object p1, p0, Lg9/g;->C:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lh9/a;->i0:Z

    return-void
.end method


# virtual methods
.method public O()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lg9/a;->N()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public P()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-super {p0}, Lh9/b;->P()Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lh9/a;->k0:Lme/carda/awesome_notifications/core/enumerators/k;

    const-string v2, "actionLifeCycle"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lh9/a;->l0:Lme/carda/awesome_notifications/core/enumerators/k;

    const-string v2, "dismissedLifeCycle"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lh9/a;->g0:Ljava/lang/String;

    const-string v2, "buttonKeyPressed"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lh9/a;->h0:Ljava/lang/String;

    const-string v2, "buttonKeyInput"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lh9/a;->m0:Ljava/util/Calendar;

    const-string v2, "actionDate"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->H(Ljava/lang/String;Ljava/util/Map;Ljava/util/Calendar;)V

    iget-object v1, p0, Lh9/a;->n0:Ljava/util/Calendar;

    const-string v2, "dismissedDate"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->H(Ljava/lang/String;Ljava/util/Map;Ljava/util/Calendar;)V

    iget-object v1, p0, Lh9/a;->j0:Ljava/lang/Boolean;

    const-string v2, "isAuthenticationRequired"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public bridge synthetic R(Ljava/lang/String;)Lg9/g;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/a;->d0(Ljava/lang/String;)Lh9/a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic S(Ljava/util/Map;)Lg9/g;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/a;->e0(Ljava/util/Map;)Lh9/a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b0(Ljava/lang/String;)Lh9/b;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/a;->d0(Ljava/lang/String;)Lh9/a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/a;->d0(Ljava/lang/String;)Lh9/a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c0(Ljava/util/Map;)Lh9/b;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/a;->e0(Ljava/util/Map;)Lh9/a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lh9/a;->e0(Ljava/util/Map;)Lh9/a;

    move-result-object p1

    return-object p1
.end method

.method public d0(Ljava/lang/String;)Lh9/a;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lh9/a;

    return-object p1
.end method

.method public e0(Ljava/util/Map;)Lh9/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lh9/a;"
        }
    .end annotation

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/k;

    const-class v1, Ljava/lang/String;

    invoke-super {p0, p1}, Lh9/b;->c0(Ljava/util/Map;)Lh9/b;

    const-string v2, "buttonKeyPressed"

    const/4 v3, 0x0

    invoke-virtual {p0, p1, v2, v1, v3}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lh9/a;->g0:Ljava/lang/String;

    const-string v2, "buttonKeyInput"

    invoke-virtual {p0, p1, v2, v1, v3}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lh9/a;->h0:Ljava/lang/String;

    const-class v1, Ljava/util/Calendar;

    const-string v2, "actionDate"

    invoke-virtual {p0, p1, v2, v1, v3}, Lg9/a;->k(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v1

    iput-object v1, p0, Lh9/a;->m0:Ljava/util/Calendar;

    const-class v1, Ljava/util/Calendar;

    const-string v2, "dismissedDate"

    invoke-virtual {p0, p1, v2, v1, v3}, Lg9/a;->k(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v1

    iput-object v1, p0, Lh9/a;->n0:Ljava/util/Calendar;

    const-string v1, "actionLifeCycle"

    invoke-virtual {p0, p1, v1, v0, v3}, Lg9/a;->y(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/k;)Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v1

    iput-object v1, p0, Lh9/a;->k0:Lme/carda/awesome_notifications/core/enumerators/k;

    const-string v1, "dismissedLifeCycle"

    invoke-virtual {p0, p1, v1, v0, v3}, Lg9/a;->y(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/k;)Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v0

    iput-object v0, p0, Lh9/a;->l0:Lme/carda/awesome_notifications/core/enumerators/k;

    const-class v0, Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v2, "isAuthenticationRequired"

    invoke-virtual {p0, p1, v2, v0, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Lh9/a;->j0:Ljava/lang/Boolean;

    return-object p0
.end method

.method public f0(Lme/carda/awesome_notifications/core/enumerators/k;)V
    .locals 1

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    :try_start_0
    iput-object p1, p0, Lh9/a;->l0:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {v0}, Lk9/d;->k()Ljava/util/TimeZone;

    move-result-object p1

    invoke-virtual {v0, p1}, Lk9/d;->f(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    iput-object p1, p0, Lh9/a;->n0:Ljava/util/Calendar;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public g0(Lme/carda/awesome_notifications/core/enumerators/k;)V
    .locals 1

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    :try_start_0
    iput-object p1, p0, Lh9/a;->k0:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-virtual {v0}, Lk9/d;->k()Ljava/util/TimeZone;

    move-result-object p1

    invoke-virtual {v0, p1}, Lk9/d;->f(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    iput-object p1, p0, Lh9/a;->m0:Ljava/util/Calendar;
    :try_end_0
    .catch Lb9/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method
