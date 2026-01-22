.class public final Lb3/e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb3/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Landroid/accounts/Account;

.field private b:Ll0/b;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private final e:Lu3/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lu3/a;->k:Lu3/a;

    iput-object v0, p0, Lb3/e$a;->e:Lu3/a;

    return-void
.end method


# virtual methods
.method public a()Lb3/e;
    .locals 11

    new-instance v10, Lb3/e;

    iget-object v1, p0, Lb3/e$a;->a:Landroid/accounts/Account;

    iget-object v2, p0, Lb3/e$a;->b:Ll0/b;

    iget-object v6, p0, Lb3/e$a;->c:Ljava/lang/String;

    iget-object v7, p0, Lb3/e$a;->d:Ljava/lang/String;

    iget-object v8, p0, Lb3/e$a;->e:Lu3/a;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v9, 0x0

    move-object v0, v10

    invoke-direct/range {v0 .. v9}, Lb3/e;-><init>(Landroid/accounts/Account;Ljava/util/Set;Ljava/util/Map;ILandroid/view/View;Ljava/lang/String;Ljava/lang/String;Lu3/a;Z)V

    return-object v10
.end method

.method public b(Ljava/lang/String;)Lb3/e$a;
    .locals 0

    iput-object p1, p0, Lb3/e$a;->c:Ljava/lang/String;

    return-object p0
.end method

.method public final c(Ljava/util/Collection;)Lb3/e$a;
    .locals 1

    iget-object v0, p0, Lb3/e$a;->b:Ll0/b;

    if-nez v0, :cond_0

    new-instance v0, Ll0/b;

    invoke-direct {v0}, Ll0/b;-><init>()V

    iput-object v0, p0, Lb3/e$a;->b:Ll0/b;

    :cond_0
    iget-object v0, p0, Lb3/e$a;->b:Ll0/b;

    invoke-virtual {v0, p1}, Ll0/b;->addAll(Ljava/util/Collection;)Z

    return-object p0
.end method

.method public final d(Landroid/accounts/Account;)Lb3/e$a;
    .locals 0

    iput-object p1, p0, Lb3/e$a;->a:Landroid/accounts/Account;

    return-object p0
.end method

.method public final e(Ljava/lang/String;)Lb3/e$a;
    .locals 0

    iput-object p1, p0, Lb3/e$a;->d:Ljava/lang/String;

    return-object p0
.end method
