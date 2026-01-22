.class Lz1/n$a$a;
.super Lz1/m;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz1/n$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ll0/a;

.field final synthetic b:Lz1/n$a;


# direct methods
.method constructor <init>(Lz1/n$a;Ll0/a;)V
    .locals 0

    iput-object p1, p0, Lz1/n$a$a;->b:Lz1/n$a;

    iput-object p2, p0, Lz1/n$a$a;->a:Ll0/a;

    invoke-direct {p0}, Lz1/m;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lz1/l;)V
    .locals 2

    iget-object v0, p0, Lz1/n$a$a;->a:Ll0/a;

    iget-object v1, p0, Lz1/n$a$a;->b:Lz1/n$a;

    iget-object v1, v1, Lz1/n$a;->f:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Ll0/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p1, p0}, Lz1/l;->V(Lz1/l$f;)Lz1/l;

    return-void
.end method
