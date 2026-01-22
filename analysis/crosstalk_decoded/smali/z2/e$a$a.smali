.class public Lz2/e$a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz2/e$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private a:La3/j;

.field private b:Landroid/os/Looper;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lz2/e$a;
    .locals 4

    iget-object v0, p0, Lz2/e$a$a;->a:La3/j;

    if-nez v0, :cond_0

    new-instance v0, La3/a;

    invoke-direct {v0}, La3/a;-><init>()V

    iput-object v0, p0, Lz2/e$a$a;->a:La3/j;

    :cond_0
    iget-object v0, p0, Lz2/e$a$a;->b:Landroid/os/Looper;

    if-nez v0, :cond_1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    iput-object v0, p0, Lz2/e$a$a;->b:Landroid/os/Looper;

    :cond_1
    new-instance v0, Lz2/e$a;

    iget-object v1, p0, Lz2/e$a$a;->a:La3/j;

    iget-object v2, p0, Lz2/e$a$a;->b:Landroid/os/Looper;

    const/4 v3, 0x0

    invoke-direct {v0, v1, v3, v2, v3}, Lz2/e$a;-><init>(La3/j;Landroid/accounts/Account;Landroid/os/Looper;Lz2/p;)V

    return-object v0
.end method
