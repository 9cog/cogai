.class final Lo3/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/common/api/internal/c$b;


# instance fields
.field final synthetic a:Lo3/d0;


# direct methods
.method constructor <init>(Lo3/d0;)V
    .locals 0

    iput-object p1, p0, Lo3/c0;->a:Lo3/d0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lt3/e;

    iget-object p1, p0, Lo3/c0;->a:Lo3/d0;

    invoke-virtual {p1}, Lo3/d0;->H1()Lo3/z;

    move-result-object p1

    invoke-interface {p1}, Lo3/z;->a()V

    return-void
.end method

.method public final b()V
    .locals 0

    return-void
.end method
