.class public Lg9/g;
.super Lg9/a;
.source "SourceFile"


# instance fields
.field public A:Ljava/lang/Boolean;

.field public B:Ljava/lang/Boolean;

.field public C:Ljava/lang/Boolean;

.field public D:Ljava/lang/Boolean;

.field public E:Ljava/lang/Boolean;

.field public F:Ljava/lang/Integer;

.field public G:Ljava/lang/Integer;

.field public H:Ljava/lang/Integer;

.field public I:Ljava/lang/Float;

.field public J:Ljava/lang/Integer;

.field public K:Ljava/lang/Integer;

.field public L:Ljava/lang/String;

.field public M:Ljava/lang/Integer;

.field public N:Ljava/lang/Float;

.field public O:Lme/carda/awesome_notifications/core/enumerators/m;

.field public P:Ljava/lang/String;

.field public Q:Ljava/lang/String;

.field public R:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public S:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public T:Ljava/lang/Boolean;

.field public U:Ljava/lang/Boolean;

.field public V:Lme/carda/awesome_notifications/core/enumerators/a;

.field public W:Lme/carda/awesome_notifications/core/enumerators/n;

.field public X:Ljava/lang/String;

.field public Y:Lme/carda/awesome_notifications/core/enumerators/j;

.field public Z:Lme/carda/awesome_notifications/core/enumerators/o;

.field public a0:Lme/carda/awesome_notifications/core/enumerators/k;

.field public b0:Ljava/util/Calendar;

.field public c0:Lme/carda/awesome_notifications/core/enumerators/k;

.field public d0:Ljava/util/Calendar;

.field public e0:Lme/carda/awesome_notifications/core/enumerators/h;

.field public i:Z

.field public j:Z

.field public k:Ljava/lang/Integer;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/Boolean;

.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lg9/k;",
            ">;"
        }
    .end annotation
.end field

.field public r:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public s:Ljava/lang/String;

.field public t:Ljava/lang/String;

.field public u:Ljava/lang/Boolean;

.field public v:Ljava/lang/String;

.field public w:Ljava/lang/String;

.field public x:Ljava/lang/Boolean;

.field public y:Ljava/lang/String;

.field public z:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lg9/a;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lg9/g;->i:Z

    iput-boolean v0, p0, Lg9/g;->j:Z

    return-void
.end method

.method public static T(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/Map;",
            ">;)",
            "Ljava/util/List<",
            "Lg9/k;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {p0}, Lk9/k;->a(Ljava/util/List;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    new-instance v2, Lg9/k;

    invoke-direct {v2}, Lg9/k;-><init>()V

    invoke-virtual {v2, v1}, Lg9/k;->S(Ljava/util/Map;)Lg9/k;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private X(Landroid/content/Context;)V
    .locals 0

    return-void
.end method

.method private Y(Landroid/content/Context;)V
    .locals 4

    iget-object v0, p0, Lg9/a;->f:Lk9/o;

    iget-object v1, p0, Lg9/g;->v:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lk9/b;->k()Lk9/b;

    move-result-object v0

    iget-object v1, p0, Lg9/g;->v:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/m;->b(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/g;

    move-result-object v0

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/g;->Resource:Lme/carda/awesome_notifications/core/enumerators/g;

    if-ne v0, v1, :cond_1

    invoke-static {}, Lk9/b;->k()Lk9/b;

    move-result-object v0

    iget-object v1, p0, Lg9/g;->v:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Lk9/b;->l(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    :cond_1
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Small icon (\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lg9/g;->v:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\') must be a valid media native resource type."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "NotificationContentModel"

    const-string v2, "INVALID_ARGUMENTS"

    const-string v3, "arguments.invalid.smallIcon"

    invoke-virtual {p1, v1, v2, v0, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method private Z(Landroid/content/Context;)V
    .locals 0

    return-void
.end method

.method private a0(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0, p1}, Lg9/g;->X(Landroid/content/Context;)V

    invoke-direct {p0, p1}, Lg9/g;->Z(Landroid/content/Context;)V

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
    .locals 4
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

    iget-object v1, p0, Lg9/g;->k:Ljava/lang/Integer;

    const-string v2, "id"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-boolean v1, p0, Lg9/g;->j:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "randomId"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->m:Ljava/lang/String;

    const-string v2, "title"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->n:Ljava/lang/String;

    const-string v2, "body"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->o:Ljava/lang/String;

    const-string v2, "summary"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->p:Ljava/lang/Boolean;

    const-string v2, "showWhen"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->z:Ljava/lang/Boolean;

    const-string v2, "wakeUpScreen"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->A:Ljava/lang/Boolean;

    const-string v2, "fullScreenIntent"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    const-string v2, "actionType"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->x:Ljava/lang/Boolean;

    const-string v2, "locked"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->u:Ljava/lang/Boolean;

    const-string v2, "playSound"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->t:Ljava/lang/String;

    const-string v2, "customSound"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->L:Ljava/lang/String;

    const-string v2, "ticker"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->r:Ljava/util/Map;

    const-string v2, "payload"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->J(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V

    iget-object v1, p0, Lg9/g;->C:Ljava/lang/Boolean;

    const-string v2, "autoDismissible"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    const-string v3, "notificationLayout"

    invoke-virtual {p0, v3, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->Z:Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v3, "createdSource"

    invoke-virtual {p0, v3, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->a0:Lme/carda/awesome_notifications/core/enumerators/k;

    const-string v3, "createdLifeCycle"

    invoke-virtual {p0, v3, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->c0:Lme/carda/awesome_notifications/core/enumerators/k;

    const-string v3, "displayedLifeCycle"

    invoke-virtual {p0, v3, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->d0:Ljava/util/Calendar;

    const-string v3, "displayedDate"

    invoke-virtual {p0, v3, v0, v1}, Lg9/a;->H(Ljava/lang/String;Ljava/util/Map;Ljava/util/Calendar;)V

    iget-object v1, p0, Lg9/g;->b0:Ljava/util/Calendar;

    const-string v3, "createdDate"

    invoke-virtual {p0, v3, v0, v1}, Lg9/a;->H(Ljava/lang/String;Ljava/util/Map;Ljava/util/Calendar;)V

    iget-object v1, p0, Lg9/g;->l:Ljava/lang/String;

    const-string v3, "channelKey"

    invoke-virtual {p0, v3, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->e0:Lme/carda/awesome_notifications/core/enumerators/h;

    const-string v3, "category"

    invoke-virtual {p0, v3, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->C:Ljava/lang/Boolean;

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->D:Ljava/lang/Boolean;

    const-string v2, "displayOnForeground"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->E:Ljava/lang/Boolean;

    const-string v2, "displayOnBackground"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->G:Ljava/lang/Integer;

    const-string v2, "color"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->H:Ljava/lang/Integer;

    const-string v2, "backgroundColor"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->v:Ljava/lang/String;

    const-string v2, "icon"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->w:Ljava/lang/String;

    const-string v2, "largeIcon"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->y:Ljava/lang/String;

    const-string v2, "bigPicture"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->I:Ljava/lang/Float;

    const-string v2, "progress"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->J:Ljava/lang/Integer;

    const-string v2, "badge"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->K:Ljava/lang/Integer;

    const-string v2, "timeoutAfter"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->s:Ljava/lang/String;

    const-string v2, "groupKey"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->W:Lme/carda/awesome_notifications/core/enumerators/n;

    const-string v2, "privacy"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->F:Ljava/lang/Integer;

    const-string v2, "chronometer"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->X:Ljava/lang/String;

    const-string v2, "privateMessage"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->T:Ljava/lang/Boolean;

    const-string v2, "roundedLargeIcon"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->U:Ljava/lang/Boolean;

    const-string v2, "roundedBigPicture"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->M:Ljava/lang/Integer;

    const-string v2, "duration"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->O:Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v2, "playState"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->N:Ljava/lang/Float;

    const-string v2, "playbackSpeed"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/g;->q:Ljava/util/List;

    const-string v2, "messages"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->I(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V

    return-object v0
.end method

.method public Q(Landroid/content/Context;)V
    .locals 4

    iget-object v0, p0, Lg9/g;->k:Ljava/lang/Integer;

    const-string v1, "NotificationContentModel"

    if-eqz v0, :cond_4

    iget-object v0, p0, Lg9/g;->K:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v2, 0x1

    if-ge v0, v2, :cond_0

    const/4 v0, 0x0

    iput-object v0, p0, Lg9/g;->K:Ljava/lang/Integer;

    :cond_0
    invoke-static {}, Lf9/e;->h()Lf9/e;

    move-result-object v0

    iget-object v2, p0, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v0, p1, v2}, Lf9/e;->g(Landroid/content/Context;Ljava/lang/String;)Lg9/f;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-direct {p0, p1}, Lg9/g;->Y(Landroid/content/Context;)V

    iget-object v0, p0, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    if-nez v0, :cond_1

    sget-object p1, Lme/carda/awesome_notifications/core/enumerators/j;->Default:Lme/carda/awesome_notifications/core/enumerators/j;

    iput-object p1, p0, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    goto :goto_0

    :cond_1
    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/j;->BigPicture:Lme/carda/awesome_notifications/core/enumerators/j;

    if-ne v0, v1, :cond_2

    invoke-direct {p0, p1}, Lg9/g;->a0(Landroid/content/Context;)V

    :cond_2
    :goto_0
    return-void

    :cond_3
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Notification channel \'"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\' does not exist."

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "arguments.invalid.notificationContent."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lg9/g;->l:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "INVALID_ARGUMENTS"

    invoke-virtual {p1, v1, v3, v0, v2}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_4
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "MISSING_ARGUMENTS"

    const-string v2, "Notification id is required"

    const-string v3, "arguments.required.notificationContent.id"

    invoke-virtual {p1, v1, v0, v2, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public R(Ljava/lang/String;)Lg9/g;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/g;

    return-object p1
.end method

.method public S(Ljava/util/Map;)Lg9/g;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/g;"
        }
    .end annotation

    const-class v0, Ljava/lang/Float;

    const-class v1, Lme/carda/awesome_notifications/core/enumerators/k;

    const-class v2, Ljava/lang/Integer;

    const-class v3, Ljava/lang/Boolean;

    const-class v4, Ljava/lang/String;

    const/4 v5, 0x0

    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_0

    goto/16 :goto_0

    :cond_0
    invoke-virtual {p0, p1}, Lg9/g;->U(Ljava/util/Map;)V

    const/4 v6, 0x0

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const-string v7, "id"

    invoke-virtual {p0, p1, v7, v2, v6}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, p0, Lg9/g;->k:Ljava/lang/Integer;

    const-class v6, Lme/carda/awesome_notifications/core/enumerators/a;

    sget-object v7, Lme/carda/awesome_notifications/core/enumerators/a;->Default:Lme/carda/awesome_notifications/core/enumerators/a;

    const-string v8, "actionType"

    invoke-virtual {p0, p1, v8, v6, v7}, Lg9/a;->n(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/a;)Lme/carda/awesome_notifications/core/enumerators/a;

    move-result-object v6

    iput-object v6, p0, Lg9/g;->V:Lme/carda/awesome_notifications/core/enumerators/a;

    const-class v6, Ljava/util/Calendar;

    const-string v7, "createdDate"

    invoke-virtual {p0, p1, v7, v6, v5}, Lg9/a;->k(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v6

    iput-object v6, p0, Lg9/g;->b0:Ljava/util/Calendar;

    const-class v6, Ljava/util/Calendar;

    const-string v7, "displayedDate"

    invoke-virtual {p0, p1, v7, v6, v5}, Lg9/a;->k(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v6

    iput-object v6, p0, Lg9/g;->d0:Ljava/util/Calendar;

    const-string v6, "createdLifeCycle"

    invoke-virtual {p0, p1, v6, v1, v5}, Lg9/a;->y(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/k;)Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v6

    iput-object v6, p0, Lg9/g;->a0:Lme/carda/awesome_notifications/core/enumerators/k;

    const-string v6, "displayedLifeCycle"

    invoke-virtual {p0, p1, v6, v1, v5}, Lg9/a;->y(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/k;)Lme/carda/awesome_notifications/core/enumerators/k;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->c0:Lme/carda/awesome_notifications/core/enumerators/k;

    const-class v1, Lme/carda/awesome_notifications/core/enumerators/o;

    sget-object v6, Lme/carda/awesome_notifications/core/enumerators/o;->Local:Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v7, "createdSource"

    invoke-virtual {p0, p1, v7, v1, v6}, Lg9/a;->A(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/o;)Lme/carda/awesome_notifications/core/enumerators/o;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->Z:Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v1, "channelKey"

    const-string v6, "miscellaneous"

    invoke-virtual {p0, p1, v1, v4, v6}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->l:Ljava/lang/String;

    const-string v1, "color"

    invoke-virtual {p0, p1, v1, v2, v5}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->G:Ljava/lang/Integer;

    const-string v1, "backgroundColor"

    invoke-virtual {p0, p1, v1, v2, v5}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->H:Ljava/lang/Integer;

    const-string v1, "title"

    invoke-virtual {p0, p1, v1, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->m:Ljava/lang/String;

    const-string v1, "body"

    invoke-virtual {p0, p1, v1, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->n:Ljava/lang/String;

    const-string v1, "summary"

    invoke-virtual {p0, p1, v1, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->o:Ljava/lang/String;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v6, "playSound"

    invoke-virtual {p0, p1, v6, v3, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v6

    iput-object v6, p0, Lg9/g;->u:Ljava/lang/Boolean;

    const-string v6, "customSound"

    invoke-virtual {p0, p1, v6, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iput-object v6, p0, Lg9/g;->t:Ljava/lang/String;

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v7, "wakeUpScreen"

    invoke-virtual {p0, p1, v7, v3, v6}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->z:Ljava/lang/Boolean;

    const-string v7, "fullScreenIntent"

    invoke-virtual {p0, p1, v7, v3, v6}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->A:Ljava/lang/Boolean;

    const-string v7, "showWhen"

    invoke-virtual {p0, p1, v7, v3, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->p:Ljava/lang/Boolean;

    const-string v7, "locked"

    invoke-virtual {p0, p1, v7, v3, v6}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->x:Ljava/lang/Boolean;

    const-string v7, "displayOnForeground"

    invoke-virtual {p0, p1, v7, v3, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->D:Ljava/lang/Boolean;

    const-string v7, "displayOnBackground"

    invoke-virtual {p0, p1, v7, v3, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->E:Ljava/lang/Boolean;

    const-string v7, "hideLargeIconOnExpand"

    invoke-virtual {p0, p1, v7, v3, v6}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->B:Ljava/lang/Boolean;

    const-class v7, Lme/carda/awesome_notifications/core/enumerators/j;

    sget-object v8, Lme/carda/awesome_notifications/core/enumerators/j;->Default:Lme/carda/awesome_notifications/core/enumerators/j;

    const-string v9, "notificationLayout"

    invoke-virtual {p0, p1, v9, v7, v8}, Lg9/a;->x(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/j;)Lme/carda/awesome_notifications/core/enumerators/j;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->Y:Lme/carda/awesome_notifications/core/enumerators/j;

    const-class v7, Lme/carda/awesome_notifications/core/enumerators/n;

    sget-object v8, Lme/carda/awesome_notifications/core/enumerators/n;->Private:Lme/carda/awesome_notifications/core/enumerators/n;

    const-string v9, "privacy"

    invoke-virtual {p0, p1, v9, v7, v8}, Lg9/a;->z(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/n;)Lme/carda/awesome_notifications/core/enumerators/n;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->W:Lme/carda/awesome_notifications/core/enumerators/n;

    const-class v7, Lme/carda/awesome_notifications/core/enumerators/h;

    const-string v8, "category"

    invoke-virtual {p0, p1, v8, v7, v5}, Lg9/a;->v(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/h;)Lme/carda/awesome_notifications/core/enumerators/h;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->e0:Lme/carda/awesome_notifications/core/enumerators/h;

    const-string v7, "privateMessage"

    invoke-virtual {p0, p1, v7, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->X:Ljava/lang/String;

    const-string v7, "icon"

    invoke-virtual {p0, p1, v7, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->v:Ljava/lang/String;

    const-string v7, "largeIcon"

    invoke-virtual {p0, p1, v7, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->w:Ljava/lang/String;

    const-string v7, "bigPicture"

    invoke-virtual {p0, p1, v7, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->y:Ljava/lang/String;

    const-string v7, "payload"

    invoke-virtual {p0, p1, v7, v5}, Lg9/a;->E(Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v7

    iput-object v7, p0, Lg9/g;->r:Ljava/util/Map;

    const-string v7, "autoDismissible"

    invoke-virtual {p0, p1, v7, v3, v1}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->C:Ljava/lang/Boolean;

    const-string v1, "progress"

    invoke-virtual {p0, p1, v1, v0, v5}, Lg9/a;->f(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Float;)Ljava/lang/Float;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->I:Ljava/lang/Float;

    const-string v1, "badge"

    invoke-virtual {p0, p1, v1, v2, v5}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->J:Ljava/lang/Integer;

    const-string v1, "timeoutAfter"

    invoke-virtual {p0, p1, v1, v2, v5}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->K:Ljava/lang/Integer;

    const-string v1, "groupKey"

    invoke-virtual {p0, p1, v1, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->s:Ljava/lang/String;

    const-string v1, "chronometer"

    invoke-virtual {p0, p1, v1, v2, v5}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->F:Ljava/lang/Integer;

    const-string v1, "ticker"

    invoke-virtual {p0, p1, v1, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->L:Ljava/lang/String;

    const-string v1, "roundedLargeIcon"

    invoke-virtual {p0, p1, v1, v3, v6}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->T:Ljava/lang/Boolean;

    const-string v1, "roundedBigPicture"

    invoke-virtual {p0, p1, v1, v3, v6}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->U:Ljava/lang/Boolean;

    const-string v1, "duration"

    invoke-virtual {p0, p1, v1, v2, v5}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lg9/g;->M:Ljava/lang/Integer;

    const-string v1, "playbackSpeed"

    invoke-virtual {p0, p1, v1, v0, v5}, Lg9/a;->f(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Float;)Ljava/lang/Float;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->N:Ljava/lang/Float;

    const-string v0, "playState"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lme/carda/awesome_notifications/core/enumerators/m;->i(Ljava/lang/Object;)Lme/carda/awesome_notifications/core/enumerators/m;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->O:Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v0, "titleLocKey"

    invoke-virtual {p0, p1, v0, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->P:Ljava/lang/String;

    const-string v0, "bodyLocKey"

    invoke-virtual {p0, p1, v0, v4, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->Q:Ljava/lang/String;

    const-string v0, "titleLocArgs"

    invoke-virtual {p0, p1, v0, v5}, Lg9/a;->D(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->R:Ljava/util/List;

    const-string v0, "bodyLocArgs"

    invoke-virtual {p0, p1, v0, v5}, Lg9/a;->D(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->S:Ljava/util/List;

    const-string v0, "messages"

    invoke-virtual {p0, p1, v0, v5}, Lg9/a;->D(Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lg9/g;->T(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lg9/g;->q:Ljava/util/List;

    return-object p0

    :cond_1
    :goto_0
    return-object v5
.end method

.method public U(Ljava/util/Map;)V
    .locals 5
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

    const-string v1, "autoCancel is now deprecated. Please use autoDismissible instead."

    invoke-static {v2, v1}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    const-class v1, Ljava/lang/Boolean;

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, p1, v0, v1, v3}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->C:Ljava/lang/Boolean;

    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    const-string v4, "AppKilled"

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const-string v3, "AppKilled is now deprecated. Please use Terminated instead."

    invoke-static {v2, v3}, Le9/a;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/k;->Terminated:Lme/carda/awesome_notifications/core/enumerators/k;

    invoke-interface {p1, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    return-void
.end method

.method public V(Lme/carda/awesome_notifications/core/enumerators/k;Lme/carda/awesome_notifications/core/enumerators/o;)Z
    .locals 1

    iget-object v0, p0, Lg9/g;->b0:Ljava/util/Calendar;

    if-nez v0, :cond_0

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-virtual {v0}, Lk9/d;->e()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->b0:Ljava/util/Calendar;

    iput-object p1, p0, Lg9/g;->a0:Lme/carda/awesome_notifications/core/enumerators/k;

    iput-object p2, p0, Lg9/g;->Z:Lme/carda/awesome_notifications/core/enumerators/o;

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public W(Lme/carda/awesome_notifications/core/enumerators/k;)Z
    .locals 1

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v0

    invoke-virtual {v0}, Lk9/d;->e()Ljava/util/Calendar;

    move-result-object v0

    iput-object v0, p0, Lg9/g;->d0:Ljava/util/Calendar;

    iput-object p1, p0, Lg9/g;->c0:Lme/carda/awesome_notifications/core/enumerators/k;

    const/4 p1, 0x1

    return p1
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/g;->R(Ljava/lang/String;)Lg9/g;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/g;->S(Ljava/util/Map;)Lg9/g;

    move-result-object p1

    return-object p1
.end method
