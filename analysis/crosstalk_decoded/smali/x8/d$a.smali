.class Lx8/d$a;
.super Landroid/support/v4/media/session/MediaSessionCompat$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lx8/d;->N(Landroid/content/Context;Lg9/l;Landroidx/core/app/w$e;Landroid/content/Intent;Lg9/f;)Ljava/lang/Boolean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic f:Landroid/content/Context;

.field final synthetic g:Landroid/content/Intent;

.field final synthetic h:Lg9/l;

.field final synthetic i:Lg9/f;

.field final synthetic j:Lx8/d;


# direct methods
.method constructor <init>(Lx8/d;Landroid/content/Context;Landroid/content/Intent;Lg9/l;Lg9/f;)V
    .locals 0

    iput-object p1, p0, Lx8/d$a;->j:Lx8/d;

    iput-object p2, p0, Lx8/d$a;->f:Landroid/content/Context;

    iput-object p3, p0, Lx8/d$a;->g:Landroid/content/Intent;

    iput-object p4, p0, Lx8/d$a;->h:Lg9/l;

    iput-object p5, p0, Lx8/d$a;->i:Lg9/f;

    invoke-direct {p0}, Landroid/support/v4/media/session/MediaSessionCompat$b;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    invoke-super/range {p0 .. p2}, Landroid/support/v4/media/session/MediaSessionCompat$b;->e(Ljava/lang/String;Landroid/os/Bundle;)V

    const-string v3, "enabled"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v4

    const-string v5, "autoDismissible"

    invoke-virtual {v2, v5}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v6

    const-string v7, "isAuthenticationRequired"

    invoke-virtual {v2, v7}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v8

    const-string v9, "showInCompactView"

    invoke-virtual {v2, v9}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v10

    const-string v11, "actionType"

    invoke-virtual {v2, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lme/carda/awesome_notifications/core/enumerators/a;->i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/a;

    move-result-object v2

    iget-object v12, v0, Lx8/d$a;->j:Lx8/d;

    iget-object v13, v0, Lx8/d$a;->f:Landroid/content/Context;

    iget-object v14, v0, Lx8/d$a;->g:Landroid/content/Intent;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v20, v11

    const-string v11, "ACTION_NOTIFICATION_"

    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    iget-object v11, v0, Lx8/d$a;->h:Lg9/l;

    iget-object v1, v0, Lx8/d$a;->i:Lg9/f;

    move-object/from16 v21, v3

    sget-object v3, Lme/carda/awesome_notifications/core/enumerators/a;->Default:Lme/carda/awesome_notifications/core/enumerators/a;

    move/from16 v22, v4

    if-ne v2, v3, :cond_0

    iget-object v4, v0, Lx8/d$a;->j:Lx8/d;

    move-object/from16 v23, v9

    iget-object v9, v0, Lx8/d$a;->f:Landroid/content/Context;

    invoke-virtual {v4, v9}, Lx8/d;->l(Landroid/content/Context;)Ljava/lang/Class;

    move-result-object v4

    goto :goto_0

    :cond_0
    move-object/from16 v23, v9

    sget-object v4, Lt8/a;->i:Ljava/lang/Class;

    :goto_0
    move-object/from16 v19, v4

    move-object/from16 v16, v11

    move-object/from16 v17, v1

    move-object/from16 v18, v2

    invoke-virtual/range {v12 .. v19}, Lx8/d;->c(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lg9/l;Lg9/f;Lme/carda/awesome_notifications/core/enumerators/a;Ljava/lang/Class;)Landroid/content/Intent;

    move-result-object v1

    if-ne v2, v3, :cond_1

    const/high16 v4, 0x10000000

    invoke-virtual {v1, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_1
    invoke-virtual {v1, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {v1, v7, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-object/from16 v4, v23

    invoke-virtual {v1, v4, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-object/from16 v5, v21

    move/from16 v4, v22

    invoke-virtual {v1, v5, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const-string v5, "key"

    move-object/from16 v6, p1

    invoke-virtual {v1, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    if-nez v2, :cond_2

    invoke-virtual {v3}, Lme/carda/awesome_notifications/core/enumerators/a;->g()Ljava/lang/String;

    move-result-object v5

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Lme/carda/awesome_notifications/core/enumerators/a;->g()Ljava/lang/String;

    move-result-object v5

    :goto_1
    move-object/from16 v6, v20

    invoke-virtual {v1, v6, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    if-eqz v2, :cond_4

    if-eqz v4, :cond_4

    if-ne v2, v3, :cond_3

    iget-object v2, v0, Lx8/d$a;->f:Landroid/content/Context;

    invoke-virtual {v2, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    goto :goto_2

    :cond_3
    iget-object v2, v0, Lx8/d$a;->f:Landroid/content/Context;

    invoke-virtual {v2, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    :cond_4
    :goto_2
    return-void
.end method
