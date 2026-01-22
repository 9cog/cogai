.class final synthetic Lo3/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La3/i;


# instance fields
.field private final synthetic a:Lt3/g;


# direct methods
.method synthetic constructor <init>(Lt3/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo3/t;->a:Lt3/g;

    return-void
.end method


# virtual methods
.method public final synthetic accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    check-cast p2, Lw3/m;

    check-cast p1, Lo3/e0;

    iget-object v0, p0, Lo3/t;->a:Lt3/g;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "locationSettingsRequest can\'t be null"

    invoke-static {v1, v2}, Lb3/r;->b(ZLjava/lang/Object;)V

    invoke-virtual {p1}, Lb3/c;->C()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lo3/g1;

    new-instance v1, Lo3/v;

    invoke-direct {v1, p2}, Lo3/v;-><init>(Lw3/m;)V

    const/4 p2, 0x0

    invoke-interface {p1, v0, v1, p2}, Lo3/g1;->h1(Lt3/g;Lo3/c;Ljava/lang/String;)V

    return-void
.end method
