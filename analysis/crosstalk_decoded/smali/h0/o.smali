.class public final synthetic Lh0/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/concurrent/futures/c$c;


# instance fields
.field public final synthetic a:Lh0/u;

.field public final synthetic b:Lx/z;

.field public final synthetic c:Lh0/e0;


# direct methods
.method public synthetic constructor <init>(Lh0/u;Lx/z;Lh0/e0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/o;->a:Lh0/u;

    iput-object p2, p0, Lh0/o;->b:Lx/z;

    iput-object p3, p0, Lh0/o;->c:Lh0/e0;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lh0/o;->a:Lh0/u;

    iget-object v1, p0, Lh0/o;->b:Lx/z;

    iget-object v2, p0, Lh0/o;->c:Lh0/e0;

    invoke-static {v0, v1, v2, p1}, Lh0/u;->h(Lh0/u;Lx/z;Lh0/e0;Landroidx/concurrent/futures/c$a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
