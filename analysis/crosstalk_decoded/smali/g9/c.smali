.class public Lg9/c;
.super Lg9/a;
.source "SourceFile"


# instance fields
.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/Integer;

.field public m:Ljava/lang/Boolean;

.field public n:Ljava/lang/Boolean;

.field public o:Ljava/lang/Boolean;

.field public p:Ljava/lang/Boolean;

.field public q:Ljava/lang/Boolean;

.field public r:Ljava/lang/Boolean;

.field public s:Lme/carda/awesome_notifications/core/enumerators/a;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lg9/a;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, p0, Lg9/c;->n:Ljava/lang/Boolean;

    iput-object v0, p0, Lg9/c;->o:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v1, p0, Lg9/c;->p:Ljava/lang/Boolean;

    iput-object v0, p0, Lg9/c;->q:Ljava/lang/Boolean;

    iput-object v0, p0, Lg9/c;->r:Ljava/lang/Boolean;

    return-void
.end method

.method private R()V
    .locals 2

    iget-object v0, p0, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/a;->InputField:Lme/carda/awesome_notifications/core/enumerators/a;

    if-ne v0, v1, :cond_0

    const-string v0, "AwesomeNotifications"

    const-string v1, "InputField is deprecated. Please use requireInputText instead."

    invoke-static {v0, v1}, Le9/a;->a(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/a;->SilentAction:Lme/carda/awesome_notifications/core/enumerators/a;

    iput-object v0, p0, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lg9/c;->n:Ljava/lang/Boolean;

    :cond_0
    return-void
.end method

.method private U(Ljava/util/Map;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "autoCancel"

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "AwesomeNotifications"

    if-eqz v1, :cond_0

    const-string v1, "autoCancel is deprecated. Please use autoDismissible instead."

    invoke-static {v2, v1}, Le9/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    const-class v1, Ljava/lang/Boolean;

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, p1, v0, v1, v3}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lg9/c;->p:Ljava/lang/Boolean;

    :cond_0
    const-string v0, "buttonType"

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "buttonType is deprecated. Please use actionType instead."

    invoke-static {v2, v1}, Le9/a;->e(Ljava/lang/String;Ljava/lang/String;)V

    const-class v1, Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/a;->Default:Lme/carda/awesome_notifications/core/enumerators/a;

    invoke-virtual {p0, p1, v0, v1, v2}, Lg9/a;->n(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/a;)Lme/carda/awesome_notifications/core/enumerators/a;

    move-result-object p1

    iput-object p1, p0, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    :cond_1
    invoke-direct {p0}, Lg9/c;->R()V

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

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lg9/c;->i:Ljava/lang/String;

    const-string v2, "key"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->i:Ljava/lang/String;

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->j:Ljava/lang/String;

    const-string v2, "icon"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->k:Ljava/lang/String;

    const-string v2, "label"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->l:Ljava/lang/Integer;

    const-string v2, "color"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    const-string v2, "actionType"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->m:Ljava/lang/Boolean;

    const-string v2, "enabled"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->n:Ljava/lang/Boolean;

    const-string v2, "requireInputText"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->p:Ljava/lang/Boolean;

    const-string v2, "autoDismissible"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->q:Ljava/lang/Boolean;

    const-string v2, "showInCompactView"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->r:Ljava/lang/Boolean;

    const-string v2, "isDangerousOption"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/c;->o:Ljava/lang/Boolean;

    const-string v2, "isAuthenticationRequired"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public Q(Landroid/content/Context;)V
    .locals 4

    iget-object p1, p0, Lg9/a;->f:Lk9/o;

    iget-object v0, p0, Lg9/c;->i:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "MISSING_ARGUMENTS"

    const-string v1, "NotificationButtonModel"

    if-nez p1, :cond_1

    iget-object p1, p0, Lg9/a;->f:Lk9/o;

    iget-object v2, p0, Lg9/c;->k:Ljava/lang/String;

    invoke-virtual {p1, v2}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v2, "Button label is required"

    const-string v3, "arguments.invalid.button.label"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v2, "Button key is required"

    const-string v3, "arguments.invalid.button.actionKey"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public S(Ljava/lang/String;)Lg9/c;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/c;

    return-object p1
.end method

.method public T(Ljava/util/Map;)Lg9/c;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/c;"
        }
    .end annotation

    const-class v0, Ljava/lang/String;

    const-class v1, Ljava/lang/Boolean;

    invoke-direct {p0, p1}, Lg9/c;->U(Ljava/util/Map;)V

    const-string v2, "key"

    const/4 v3, 0x0

    invoke-virtual {p0, p1, v2, v0, v3}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lg9/c;->i:Ljava/lang/String;

    const-string v2, "icon"

    invoke-virtual {p0, p1, v2, v0, v3}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lg9/c;->j:Ljava/lang/String;

    const-string v2, "label"

    invoke-virtual {p0, p1, v2, v0, v3}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lg9/c;->k:Ljava/lang/String;

    const-class v0, Ljava/lang/Integer;

    const-string v2, "color"

    invoke-virtual {p0, p1, v2, v0, v3}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lg9/c;->l:Ljava/lang/Integer;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v2, Lme/carda/awesome_notifications/core/enumerators/a;->Default:Lme/carda/awesome_notifications/core/enumerators/a;

    const-string v3, "actionType"

    invoke-virtual {p0, p1, v3, v0, v2}, Lg9/a;->n(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/a;)Lme/carda/awesome_notifications/core/enumerators/a;

    move-result-object v0

    iput-object v0, p0, Lg9/c;->s:Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v2, "enabled"

    invoke-virtual {p0, p1, v2, v1, v0}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v2

    iput-object v2, p0, Lg9/c;->m:Ljava/lang/Boolean;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v3, "requireInputText"

    invoke-virtual {p0, p1, v3, v1, v2}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v3

    iput-object v3, p0, Lg9/c;->n:Ljava/lang/Boolean;

    const-string v3, "isDangerousOption"

    invoke-virtual {p0, p1, v3, v1, v2}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v3

    iput-object v3, p0, Lg9/c;->r:Ljava/lang/Boolean;

    const-string v3, "autoDismissible"

    invoke-virtual {p0, p1, v3, v1, v0}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lg9/c;->p:Ljava/lang/Boolean;

    const-string v0, "showInCompactView"

    invoke-virtual {p0, p1, v0, v1, v2}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lg9/c;->q:Ljava/lang/Boolean;

    const-string v0, "isAuthenticationRequired"

    invoke-virtual {p0, p1, v0, v1, v2}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Lg9/c;->o:Ljava/lang/Boolean;

    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/c;->S(Ljava/lang/String;)Lg9/c;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/c;->T(Ljava/util/Map;)Lg9/c;

    move-result-object p1

    return-object p1
.end method
