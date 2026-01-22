.class Lz/o$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz/o;->i(Lz/f0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lb0/c<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lz/f0;

.field final synthetic b:Lz/o;


# direct methods
.method constructor <init>(Lz/o;Lz/f0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lz/o$a;->b:Lz/o;

    iput-object p2, p0, Lz/o$a;->a:Lz/f0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lz/o$a;->c(Ljava/lang/Void;)V

    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 2

    invoke-static {}, Landroidx/camera/core/impl/utils/q;->a()V

    iget-object p1, p0, Lz/o$a;->a:Lz/f0;

    iget-object v0, p0, Lz/o$a;->b:Lz/o;

    iget-object v1, v0, Lz/o;->b:Lz/f0;

    if-ne p1, v1, :cond_0

    const/4 p1, 0x0

    iput-object p1, v0, Lz/o;->b:Lz/f0;

    :cond_0
    return-void
.end method

.method public c(Ljava/lang/Void;)V
    .locals 0

    return-void
.end method
