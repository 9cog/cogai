.class public Lg9/f;
.super Lg9/a;
.source "SourceFile"


# instance fields
.field public A:Ljava/lang/Integer;

.field public B:Ljava/lang/String;

.field public C:Ljava/lang/Long;

.field public D:Ljava/lang/Boolean;

.field public E:Ljava/lang/Boolean;

.field public F:Ljava/lang/Boolean;

.field public G:Lme/carda/awesome_notifications/core/enumerators/n;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/Boolean;

.field public m:Ljava/lang/String;

.field public n:Lme/carda/awesome_notifications/core/enumerators/i;

.field public o:Ljava/lang/Boolean;

.field public p:Ljava/lang/String;

.field public q:Lme/carda/awesome_notifications/core/enumerators/b;

.field public r:Ljava/lang/Boolean;

.field public s:[J

.field public t:Ljava/lang/Boolean;

.field public u:Ljava/lang/Integer;

.field public v:Ljava/lang/Integer;

.field public w:Ljava/lang/Integer;

.field public x:Ljava/lang/String;

.field public y:Lme/carda/awesome_notifications/core/enumerators/f;

.field public z:Lme/carda/awesome_notifications/core/enumerators/e;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lg9/a;-><init>()V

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

    iget-object v1, p0, Lg9/f;->A:Ljava/lang/Integer;

    const-string v2, "iconResourceId"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->B:Ljava/lang/String;

    const-string v2, "icon"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->C:Ljava/lang/Long;

    const-string v2, "defaultColor"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->i:Ljava/lang/String;

    const-string v2, "channelKey"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->j:Ljava/lang/String;

    const-string v2, "channelName"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->k:Ljava/lang/String;

    const-string v2, "channelDescription"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->l:Ljava/lang/Boolean;

    const-string v2, "channelShowBadge"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->m:Ljava/lang/String;

    const-string v2, "channelGroupKey"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->o:Ljava/lang/Boolean;

    const-string v2, "playSound"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->p:Ljava/lang/String;

    const-string v2, "soundSource"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->r:Ljava/lang/Boolean;

    const-string v2, "enableVibration"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->s:[J

    const-string v2, "vibrationPattern"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->t:Ljava/lang/Boolean;

    const-string v2, "enableLights"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->u:Ljava/lang/Integer;

    const-string v2, "ledColor"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->v:Ljava/lang/Integer;

    const-string v2, "ledOnMs"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->w:Ljava/lang/Integer;

    const-string v2, "ledOffMs"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->x:Ljava/lang/String;

    const-string v2, "groupKey"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->y:Lme/carda/awesome_notifications/core/enumerators/f;

    const-string v2, "groupSort"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    const-string v2, "importance"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->z:Lme/carda/awesome_notifications/core/enumerators/e;

    const-string v2, "groupAlertBehavior"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->G:Lme/carda/awesome_notifications/core/enumerators/n;

    const-string v2, "defaultPrivacy"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->q:Lme/carda/awesome_notifications/core/enumerators/b;

    const-string v2, "defaultRingtoneType"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->D:Ljava/lang/Boolean;

    const-string v2, "locked"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->E:Ljava/lang/Boolean;

    const-string v2, "onlyAlertOnce"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    iget-object v1, p0, Lg9/f;->F:Ljava/lang/Boolean;

    const-string v2, "criticalAlerts"

    invoke-virtual {p0, v2, v0, v1}, Lg9/a;->G(Ljava/lang/String;Ljava/util/Map;Ljava/io/Serializable;)V

    return-object v0
.end method

.method public Q(Landroid/content/Context;)V
    .locals 4

    iget-object v0, p0, Lg9/f;->B:Ljava/lang/String;

    const-string v1, "INVALID_ARGUMENTS"

    const-string v2, "NotificationChannelModel"

    if-eqz v0, :cond_1

    invoke-static {}, Lk9/b;->k()Lk9/b;

    move-result-object v0

    iget-object v3, p0, Lg9/f;->B:Ljava/lang/String;

    invoke-virtual {v0, v3}, Lk9/m;->b(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/g;

    move-result-object v0

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/g;->Resource:Lme/carda/awesome_notifications/core/enumerators/g;

    if-ne v0, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Icon is not a Resource media type"

    const-string v3, "arguments.invalid.notificationContent"

    invoke-virtual {p1, v2, v1, v0, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_1
    :goto_0
    iget-object v0, p0, Lg9/a;->f:Lk9/o;

    iget-object v3, p0, Lg9/f;->i:Ljava/lang/String;

    invoke-virtual {v0, v3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_9

    iget-object v0, p0, Lg9/a;->f:Lk9/o;

    iget-object v3, p0, Lg9/f;->j:Ljava/lang/String;

    invoke-virtual {v0, v3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, p0, Lg9/a;->f:Lk9/o;

    iget-object v3, p0, Lg9/f;->k:Ljava/lang/String;

    invoke-virtual {v0, v3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, Lg9/f;->o:Ljava/lang/Boolean;

    if-eqz v0, :cond_6

    iget-object v0, p0, Lg9/f;->u:Ljava/lang/Integer;

    if-eqz v0, :cond_3

    iget-object v0, p0, Lg9/f;->v:Ljava/lang/Integer;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lg9/f;->w:Ljava/lang/Integer;

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Standard led on and off times cannot be null or empty"

    const-string v3, "arguments.invalid.channel.led"

    invoke-virtual {p1, v2, v1, v0, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_3
    :goto_1
    invoke-static {}, Lk9/c;->a()Lk9/c;

    move-result-object v0

    iget-object v3, p0, Lg9/f;->o:Ljava/lang/Boolean;

    invoke-virtual {v0, v3}, Lk9/c;->b(Ljava/lang/Boolean;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lg9/a;->f:Lk9/o;

    iget-object v3, p0, Lg9/f;->p:Ljava/lang/String;

    invoke-virtual {v0, v3}, Lk9/o;->e(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {}, Lk9/a;->f()Lk9/a;

    move-result-object v0

    iget-object v3, p0, Lg9/f;->p:Ljava/lang/String;

    invoke-virtual {v0, p1, v3}, Lk9/a;->g(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Audio media is not valid"

    const-string v3, "arguments.invalid.channel.sound"

    invoke-virtual {p1, v2, v1, v0, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_5
    :goto_2
    return-void

    :cond_6
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Play sound selector cannot be null or empty"

    const-string v3, "arguments.invalid.channel.playSound"

    invoke-virtual {p1, v2, v1, v0, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_7
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Channel description cannot be null or empty"

    const-string v3, "arguments.invalid.channel.description"

    invoke-virtual {p1, v2, v1, v0, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_8
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Channel name cannot be null or empty"

    const-string v3, "arguments.invalid.channel.name"

    invoke-virtual {p1, v2, v1, v0, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1

    :cond_9
    invoke-static {}, Lb9/b;->e()Lb9/b;

    move-result-object p1

    const-string v0, "Channel key cannot be null or empty"

    const-string v3, "arguments.invalid.channel.key"

    invoke-virtual {p1, v2, v1, v0, v3}, Lb9/b;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;

    move-result-object p1

    throw p1
.end method

.method public R()Lg9/f;
    .locals 2

    new-instance v0, Lg9/f;

    invoke-direct {v0}, Lg9/f;-><init>()V

    iget-object v1, p0, Lg9/f;->A:Ljava/lang/Integer;

    iput-object v1, v0, Lg9/f;->A:Ljava/lang/Integer;

    iget-object v1, p0, Lg9/f;->C:Ljava/lang/Long;

    iput-object v1, v0, Lg9/f;->C:Ljava/lang/Long;

    iget-object v1, p0, Lg9/f;->i:Ljava/lang/String;

    iput-object v1, v0, Lg9/f;->i:Ljava/lang/String;

    iget-object v1, p0, Lg9/f;->j:Ljava/lang/String;

    iput-object v1, v0, Lg9/f;->j:Ljava/lang/String;

    iget-object v1, p0, Lg9/f;->k:Ljava/lang/String;

    iput-object v1, v0, Lg9/f;->k:Ljava/lang/String;

    iget-object v1, p0, Lg9/f;->l:Ljava/lang/Boolean;

    iput-object v1, v0, Lg9/f;->l:Ljava/lang/Boolean;

    iget-object v1, p0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    iput-object v1, v0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    iget-object v1, p0, Lg9/f;->o:Ljava/lang/Boolean;

    iput-object v1, v0, Lg9/f;->o:Ljava/lang/Boolean;

    iget-object v1, p0, Lg9/f;->p:Ljava/lang/String;

    iput-object v1, v0, Lg9/f;->p:Ljava/lang/String;

    iget-object v1, p0, Lg9/f;->r:Ljava/lang/Boolean;

    iput-object v1, v0, Lg9/f;->r:Ljava/lang/Boolean;

    iget-object v1, p0, Lg9/f;->s:[J

    iput-object v1, v0, Lg9/f;->s:[J

    iget-object v1, p0, Lg9/f;->t:Ljava/lang/Boolean;

    iput-object v1, v0, Lg9/f;->t:Ljava/lang/Boolean;

    iget-object v1, p0, Lg9/f;->u:Ljava/lang/Integer;

    iput-object v1, v0, Lg9/f;->u:Ljava/lang/Integer;

    iget-object v1, p0, Lg9/f;->v:Ljava/lang/Integer;

    iput-object v1, v0, Lg9/f;->v:Ljava/lang/Integer;

    iget-object v1, p0, Lg9/f;->w:Ljava/lang/Integer;

    iput-object v1, v0, Lg9/f;->w:Ljava/lang/Integer;

    iget-object v1, p0, Lg9/f;->x:Ljava/lang/String;

    iput-object v1, v0, Lg9/f;->x:Ljava/lang/String;

    iget-object v1, p0, Lg9/f;->D:Ljava/lang/Boolean;

    iput-object v1, v0, Lg9/f;->D:Ljava/lang/Boolean;

    iget-object v1, p0, Lg9/f;->E:Ljava/lang/Boolean;

    iput-object v1, v0, Lg9/f;->E:Ljava/lang/Boolean;

    iget-object v1, p0, Lg9/f;->G:Lme/carda/awesome_notifications/core/enumerators/n;

    iput-object v1, v0, Lg9/f;->G:Lme/carda/awesome_notifications/core/enumerators/n;

    iget-object v1, p0, Lg9/f;->q:Lme/carda/awesome_notifications/core/enumerators/b;

    iput-object v1, v0, Lg9/f;->q:Lme/carda/awesome_notifications/core/enumerators/b;

    iget-object v1, p0, Lg9/f;->y:Lme/carda/awesome_notifications/core/enumerators/f;

    iput-object v1, v0, Lg9/f;->y:Lme/carda/awesome_notifications/core/enumerators/f;

    iget-object v1, p0, Lg9/f;->z:Lme/carda/awesome_notifications/core/enumerators/e;

    iput-object v1, v0, Lg9/f;->z:Lme/carda/awesome_notifications/core/enumerators/e;

    iget-object v1, p0, Lg9/f;->F:Ljava/lang/Boolean;

    iput-object v1, v0, Lg9/f;->F:Ljava/lang/Boolean;

    return-object v0
.end method

.method public S(Ljava/lang/String;)Lg9/f;
    .locals 0

    invoke-super {p0, p1}, Lg9/a;->M(Ljava/lang/String;)Lg9/a;

    move-result-object p1

    check-cast p1, Lg9/f;

    return-object p1
.end method

.method public T(Ljava/util/Map;)Lg9/f;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lg9/f;"
        }
    .end annotation

    const-class v0, Ljava/lang/Integer;

    const-class v1, Ljava/lang/Boolean;

    const-class v2, Ljava/lang/String;

    const-string v3, "iconResourceId"

    const/4 v4, 0x0

    invoke-virtual {p0, p1, v3, v0, v4}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, p0, Lg9/f;->A:Ljava/lang/Integer;

    const-string v3, "icon"

    invoke-virtual {p0, p1, v3, v2, v4}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lg9/f;->B:Ljava/lang/String;

    const-class v3, Ljava/lang/Long;

    const-wide v5, 0xff000000L

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    const-string v6, "defaultColor"

    invoke-virtual {p0, p1, v6, v3, v5}, Lg9/a;->i(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Long;)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, p0, Lg9/f;->C:Ljava/lang/Long;

    const-string v3, "channelKey"

    const-string v5, "miscellaneous"

    invoke-virtual {p0, p1, v3, v2, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lg9/f;->i:Ljava/lang/String;

    const-string v3, "channelName"

    const-string v5, "Notifications"

    invoke-virtual {p0, p1, v3, v2, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lg9/f;->j:Ljava/lang/String;

    const-string v3, "channelDescription"

    invoke-virtual {p0, p1, v3, v2, v5}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lg9/f;->k:Ljava/lang/String;

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v5, "channelShowBadge"

    invoke-virtual {p0, p1, v5, v1, v3}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, p0, Lg9/f;->l:Ljava/lang/Boolean;

    const-string v5, "channelGroupKey"

    invoke-virtual {p0, p1, v5, v2, v4}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lg9/f;->m:Ljava/lang/String;

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v6, "playSound"

    invoke-virtual {p0, p1, v6, v1, v5}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v6

    iput-object v6, p0, Lg9/f;->o:Ljava/lang/Boolean;

    const-string v6, "soundSource"

    invoke-virtual {p0, p1, v6, v2, v4}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iput-object v6, p0, Lg9/f;->p:Ljava/lang/String;

    const-string v6, "criticalAlerts"

    invoke-virtual {p0, p1, v6, v1, v3}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v6

    iput-object v6, p0, Lg9/f;->F:Ljava/lang/Boolean;

    const-string v6, "enableVibration"

    invoke-virtual {p0, p1, v6, v1, v5}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v6

    iput-object v6, p0, Lg9/f;->r:Ljava/lang/Boolean;

    const-class v6, [J

    const-string v7, "vibrationPattern"

    invoke-virtual {p0, p1, v7, v6, v4}, Lg9/a;->B(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;[J)[J

    move-result-object v6

    iput-object v6, p0, Lg9/f;->s:[J

    const/4 v6, -0x1

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const-string v7, "ledColor"

    invoke-virtual {p0, p1, v7, v0, v6}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v6

    iput-object v6, p0, Lg9/f;->u:Ljava/lang/Integer;

    const-string v6, "enableLights"

    invoke-virtual {p0, p1, v6, v1, v5}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, p0, Lg9/f;->t:Ljava/lang/Boolean;

    const/16 v5, 0x12c

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v6, "ledOnMs"

    invoke-virtual {p0, p1, v6, v0, v5}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v5

    iput-object v5, p0, Lg9/f;->v:Ljava/lang/Integer;

    const/16 v5, 0x2bc

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v6, "ledOffMs"

    invoke-virtual {p0, p1, v6, v0, v5}, Lg9/a;->h(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Integer;)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lg9/f;->w:Ljava/lang/Integer;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/i;

    sget-object v5, Lme/carda/awesome_notifications/core/enumerators/i;->Default:Lme/carda/awesome_notifications/core/enumerators/i;

    const-string v6, "importance"

    invoke-virtual {p0, p1, v6, v0, v5}, Lg9/a;->w(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/i;)Lme/carda/awesome_notifications/core/enumerators/i;

    move-result-object v0

    iput-object v0, p0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/f;

    sget-object v5, Lme/carda/awesome_notifications/core/enumerators/f;->Desc:Lme/carda/awesome_notifications/core/enumerators/f;

    const-string v6, "groupSort"

    invoke-virtual {p0, p1, v6, v0, v5}, Lg9/a;->u(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/f;)Lme/carda/awesome_notifications/core/enumerators/f;

    move-result-object v0

    iput-object v0, p0, Lg9/f;->y:Lme/carda/awesome_notifications/core/enumerators/f;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/e;

    sget-object v5, Lme/carda/awesome_notifications/core/enumerators/e;->All:Lme/carda/awesome_notifications/core/enumerators/e;

    const-string v6, "groupAlertBehavior"

    invoke-virtual {p0, p1, v6, v0, v5}, Lg9/a;->t(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/e;)Lme/carda/awesome_notifications/core/enumerators/e;

    move-result-object v0

    iput-object v0, p0, Lg9/f;->z:Lme/carda/awesome_notifications/core/enumerators/e;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/n;

    sget-object v5, Lme/carda/awesome_notifications/core/enumerators/n;->Private:Lme/carda/awesome_notifications/core/enumerators/n;

    const-string v6, "defaultPrivacy"

    invoke-virtual {p0, p1, v6, v0, v5}, Lg9/a;->z(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/n;)Lme/carda/awesome_notifications/core/enumerators/n;

    move-result-object v0

    iput-object v0, p0, Lg9/f;->G:Lme/carda/awesome_notifications/core/enumerators/n;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/b;

    sget-object v5, Lme/carda/awesome_notifications/core/enumerators/b;->Notification:Lme/carda/awesome_notifications/core/enumerators/b;

    const-string v6, "defaultRingtoneType"

    invoke-virtual {p0, p1, v6, v0, v5}, Lg9/a;->p(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Lme/carda/awesome_notifications/core/enumerators/b;)Lme/carda/awesome_notifications/core/enumerators/b;

    move-result-object v0

    iput-object v0, p0, Lg9/f;->q:Lme/carda/awesome_notifications/core/enumerators/b;

    const-string v0, "groupKey"

    invoke-virtual {p0, p1, v0, v2, v4}, Lg9/a;->j(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lg9/f;->x:Ljava/lang/String;

    const-string v0, "locked"

    invoke-virtual {p0, p1, v0, v1, v3}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, Lg9/f;->D:Ljava/lang/Boolean;

    const-string v0, "onlyAlertOnce"

    invoke-virtual {p0, p1, v0, v1, v3}, Lg9/a;->e(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Lg9/f;->E:Ljava/lang/Boolean;

    return-object p0
.end method

.method public U(Landroid/content/Context;Z)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0, p1}, Lg9/f;->W(Landroid/content/Context;)V

    if-eqz p2, :cond_0

    invoke-virtual {p0}, Lg9/f;->O()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lg9/a;->f:Lk9/o;

    invoke-virtual {p2, p1}, Lk9/o;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0}, Lg9/f;->R()Lg9/f;

    move-result-object p1

    const-string p2, ""

    iput-object p2, p1, Lg9/f;->j:Ljava/lang/String;

    iput-object p2, p1, Lg9/f;->k:Ljava/lang/String;

    const/4 p2, 0x0

    iput-object p2, p1, Lg9/f;->x:Ljava/lang/String;

    invoke-virtual {p1}, Lg9/f;->O()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, Lg9/f;->i:Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "_"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lg9/a;->f:Lk9/o;

    invoke-virtual {v0, p1}, Lk9/o;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public V()Z
    .locals 2

    iget-object v0, p0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    if-eqz v0, :cond_0

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/i;->None:Lme/carda/awesome_notifications/core/enumerators/i;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public W(Landroid/content/Context;)V
    .locals 2

    iget-object v0, p0, Lg9/f;->A:Ljava/lang/Integer;

    if-nez v0, :cond_1

    iget-object v0, p0, Lg9/f;->B:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-static {}, Lk9/b;->k()Lk9/b;

    move-result-object v0

    iget-object v1, p0, Lg9/f;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lk9/m;->b(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/g;

    move-result-object v0

    sget-object v1, Lme/carda/awesome_notifications/core/enumerators/g;->Resource:Lme/carda/awesome_notifications/core/enumerators/g;

    if-ne v0, v1, :cond_1

    invoke-static {}, Lk9/b;->k()Lk9/b;

    move-result-object v0

    iget-object v1, p0, Lg9/f;->B:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Lk9/b;->j(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-lez p1, :cond_0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Lg9/f;->A:Ljava/lang/Integer;

    :cond_1
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/String;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/f;->S(Ljava/lang/String;)Lg9/f;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lg9/f;->R()Lg9/f;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic d(Ljava/util/Map;)Lg9/a;
    .locals 0

    invoke-virtual {p0, p1}, Lg9/f;->T(Ljava/util/Map;)Lg9/f;

    move-result-object p1

    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    invoke-super {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Lg9/f;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lg9/f;

    iget-object v0, p1, Lg9/f;->A:Ljava/lang/Integer;

    iget-object v3, p0, Lg9/f;->A:Ljava/lang/Integer;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->C:Ljava/lang/Long;

    iget-object v3, p0, Lg9/f;->C:Ljava/lang/Long;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->i:Ljava/lang/String;

    iget-object v3, p0, Lg9/f;->i:Ljava/lang/String;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->j:Ljava/lang/String;

    iget-object v3, p0, Lg9/f;->j:Ljava/lang/String;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->k:Ljava/lang/String;

    iget-object v3, p0, Lg9/f;->k:Ljava/lang/String;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->l:Ljava/lang/Boolean;

    iget-object v3, p0, Lg9/f;->l:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    iget-object v3, p0, Lg9/f;->n:Lme/carda/awesome_notifications/core/enumerators/i;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->o:Ljava/lang/Boolean;

    iget-object v3, p0, Lg9/f;->o:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->p:Ljava/lang/String;

    iget-object v3, p0, Lg9/f;->p:Ljava/lang/String;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->r:Ljava/lang/Boolean;

    iget-object v3, p0, Lg9/f;->r:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->s:[J

    iget-object v3, p0, Lg9/f;->s:[J

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->t:Ljava/lang/Boolean;

    iget-object v3, p0, Lg9/f;->t:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->u:Ljava/lang/Integer;

    iget-object v3, p0, Lg9/f;->u:Ljava/lang/Integer;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->v:Ljava/lang/Integer;

    iget-object v3, p0, Lg9/f;->v:Ljava/lang/Integer;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->w:Ljava/lang/Integer;

    iget-object v3, p0, Lg9/f;->w:Ljava/lang/Integer;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->x:Ljava/lang/String;

    iget-object v3, p0, Lg9/f;->x:Ljava/lang/String;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->D:Ljava/lang/Boolean;

    iget-object v3, p0, Lg9/f;->D:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->F:Ljava/lang/Boolean;

    iget-object v3, p0, Lg9/f;->F:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->E:Ljava/lang/Boolean;

    iget-object v3, p0, Lg9/f;->E:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->G:Lme/carda/awesome_notifications/core/enumerators/n;

    iget-object v3, p0, Lg9/f;->G:Lme/carda/awesome_notifications/core/enumerators/n;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->q:Lme/carda/awesome_notifications/core/enumerators/b;

    iget-object v3, p0, Lg9/f;->q:Lme/carda/awesome_notifications/core/enumerators/b;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p1, Lg9/f;->y:Lme/carda/awesome_notifications/core/enumerators/f;

    iget-object v3, p0, Lg9/f;->y:Lme/carda/awesome_notifications/core/enumerators/f;

    invoke-static {v0, v3}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object p1, p1, Lg9/f;->z:Lme/carda/awesome_notifications/core/enumerators/e;

    iget-object v0, p0, Lg9/f;->z:Lme/carda/awesome_notifications/core/enumerators/e;

    invoke-static {p1, v0}, Lk9/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_0
    return v1
.end method
