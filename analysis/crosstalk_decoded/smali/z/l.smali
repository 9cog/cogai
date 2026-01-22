.class public final synthetic Lz/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw0/a;


# instance fields
.field public final synthetic a:Lz/o;

.field public final synthetic b:Lz/x;


# direct methods
.method public synthetic constructor <init>(Lz/o;Lz/x;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/l;->a:Lz/o;

    iput-object p2, p0, Lz/l;->b:Lz/x;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lz/l;->a:Lz/o;

    iget-object v1, p0, Lz/l;->b:Lz/x;

    check-cast p1, Lz/f0;

    invoke-static {v0, v1, p1}, Lz/o;->a(Lz/o;Lz/x;Lz/f0;)V

    return-void
.end method
