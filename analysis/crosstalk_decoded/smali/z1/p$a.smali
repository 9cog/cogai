.class Lz1/p$a;
.super Lz1/m;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz1/p;->Z()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lz1/l;

.field final synthetic b:Lz1/p;


# direct methods
.method constructor <init>(Lz1/p;Lz1/l;)V
    .locals 0

    iput-object p1, p0, Lz1/p$a;->b:Lz1/p;

    iput-object p2, p0, Lz1/p$a;->a:Lz1/l;

    invoke-direct {p0}, Lz1/m;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lz1/l;)V
    .locals 1

    iget-object v0, p0, Lz1/p$a;->a:Lz1/l;

    invoke-virtual {v0}, Lz1/l;->Z()V

    invoke-virtual {p1, p0}, Lz1/l;->V(Lz1/l$f;)Lz1/l;

    return-void
.end method
