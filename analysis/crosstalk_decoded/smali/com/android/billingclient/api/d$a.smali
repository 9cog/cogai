.class public final Lcom/android/billingclient/api/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/billingclient/api/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private volatile a:Lcom/android/billingclient/api/m0;

.field private final b:Landroid/content/Context;

.field private volatile c:Lc2/o;

.field private volatile d:Lc2/c;

.field private volatile e:Lc2/r;

.field private volatile f:Z

.field private volatile g:Z


# direct methods
.method synthetic constructor <init>(Landroid/content/Context;Lc2/a1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/android/billingclient/api/d$a;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public a()Lcom/android/billingclient/api/d;
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->b:Landroid/content/Context;

    if-eqz v1, :cond_a

    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->d:Lc2/c;

    if-eqz v1, :cond_1

    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->e:Lc2/r;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Please provide only one valid listener for alternative billing/user choice billing updates."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->c:Lc2/o;

    if-nez v1, :cond_6

    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->d:Lc2/c;

    if-nez v1, :cond_5

    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->e:Lc2/r;

    if-nez v1, :cond_4

    iget-boolean v1, v0, Lcom/android/billingclient/api/d$a;->f:Z

    if-nez v1, :cond_3

    iget-boolean v1, v0, Lcom/android/billingclient/api/d$a;->g:Z

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Please provide a valid listener for purchases updates."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    :goto_1
    new-instance v1, Lcom/android/billingclient/api/e;

    iget-object v2, v0, Lcom/android/billingclient/api/d$a;->b:Landroid/content/Context;

    const/4 v3, 0x0

    invoke-direct {v1, v3, v2, v3, v3}, Lcom/android/billingclient/api/e;-><init>(Ljava/lang/String;Landroid/content/Context;Lcom/android/billingclient/api/h0;Ljava/util/concurrent/ExecutorService;)V

    return-object v1

    :cond_4
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_5
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Please provide a valid listener for Google Play Billing purchases updates when enabling Alternative Billing."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_6
    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->a:Lcom/android/billingclient/api/m0;

    if-eqz v1, :cond_9

    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->c:Lc2/o;

    if-eqz v1, :cond_8

    iget-object v1, v0, Lcom/android/billingclient/api/d$a;->e:Lc2/r;

    if-nez v1, :cond_7

    new-instance v1, Lcom/android/billingclient/api/e;

    const/4 v3, 0x0

    iget-object v4, v0, Lcom/android/billingclient/api/d$a;->a:Lcom/android/billingclient/api/m0;

    iget-object v5, v0, Lcom/android/billingclient/api/d$a;->b:Landroid/content/Context;

    iget-object v6, v0, Lcom/android/billingclient/api/d$a;->c:Lc2/o;

    iget-object v7, v0, Lcom/android/billingclient/api/d$a;->d:Lc2/c;

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v2, v1

    invoke-direct/range {v2 .. v9}, Lcom/android/billingclient/api/e;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/m0;Landroid/content/Context;Lc2/o;Lc2/c;Lcom/android/billingclient/api/h0;Ljava/util/concurrent/ExecutorService;)V

    return-object v1

    :cond_7
    new-instance v1, Lcom/android/billingclient/api/e;

    const/4 v11, 0x0

    iget-object v12, v0, Lcom/android/billingclient/api/d$a;->a:Lcom/android/billingclient/api/m0;

    iget-object v13, v0, Lcom/android/billingclient/api/d$a;->b:Landroid/content/Context;

    iget-object v14, v0, Lcom/android/billingclient/api/d$a;->c:Lc2/o;

    iget-object v15, v0, Lcom/android/billingclient/api/d$a;->e:Lc2/r;

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object v10, v1

    invoke-direct/range {v10 .. v17}, Lcom/android/billingclient/api/e;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/m0;Landroid/content/Context;Lc2/o;Lc2/r;Lcom/android/billingclient/api/h0;Ljava/util/concurrent/ExecutorService;)V

    return-object v1

    :cond_8
    new-instance v1, Lcom/android/billingclient/api/e;

    const/4 v3, 0x0

    iget-object v4, v0, Lcom/android/billingclient/api/d$a;->a:Lcom/android/billingclient/api/m0;

    iget-object v5, v0, Lcom/android/billingclient/api/d$a;->b:Landroid/content/Context;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v2, v1

    invoke-direct/range {v2 .. v8}, Lcom/android/billingclient/api/e;-><init>(Ljava/lang/String;Lcom/android/billingclient/api/m0;Landroid/content/Context;Lc2/k0;Lcom/android/billingclient/api/h0;Ljava/util/concurrent/ExecutorService;)V

    return-object v1

    :cond_9
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Pending purchases for one-time products must be supported."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_a
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Please provide a valid Context."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public b()Lcom/android/billingclient/api/d$a;
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/android/billingclient/api/d$a;->f:Z

    return-object p0
.end method

.method public c()Lcom/android/billingclient/api/d$a;
    .locals 2

    new-instance v0, Lcom/android/billingclient/api/l0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/android/billingclient/api/l0;-><init>(Lc2/n0;)V

    invoke-virtual {v0}, Lcom/android/billingclient/api/l0;->a()Lcom/android/billingclient/api/l0;

    invoke-virtual {v0}, Lcom/android/billingclient/api/l0;->b()Lcom/android/billingclient/api/m0;

    move-result-object v0

    iput-object v0, p0, Lcom/android/billingclient/api/d$a;->a:Lcom/android/billingclient/api/m0;

    return-object p0
.end method

.method public d(Lc2/r;)Lcom/android/billingclient/api/d$a;
    .locals 0

    iput-object p1, p0, Lcom/android/billingclient/api/d$a;->e:Lc2/r;

    return-object p0
.end method

.method public e(Lc2/o;)Lcom/android/billingclient/api/d$a;
    .locals 0

    iput-object p1, p0, Lcom/android/billingclient/api/d$a;->c:Lc2/o;

    return-object p0
.end method
