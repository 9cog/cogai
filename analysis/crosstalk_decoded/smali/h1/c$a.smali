.class final Lh1/c$a;
.super Lkotlin/jvm/internal/l;
.source "SourceFile"

# interfaces
.implements Ly7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh1/c;->c(Landroid/content/Context;Lf8/h;)Lf1/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/l;",
        "Ly7/a<",
        "Ljava/io/File;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic e:Landroid/content/Context;

.field final synthetic f:Lh1/c;


# direct methods
.method constructor <init>(Landroid/content/Context;Lh1/c;)V
    .locals 0

    iput-object p1, p0, Lh1/c$a;->e:Landroid/content/Context;

    iput-object p2, p0, Lh1/c$a;->f:Lh1/c;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/l;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/io/File;
    .locals 2

    iget-object v0, p0, Lh1/c$a;->e:Landroid/content/Context;

    const-string v1, "applicationContext"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/k;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lh1/c$a;->f:Lh1/c;

    invoke-static {v1}, Lh1/c;->b(Lh1/c;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lh1/b;->a(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lh1/c$a;->a()Ljava/io/File;

    move-result-object v0

    return-object v0
.end method
