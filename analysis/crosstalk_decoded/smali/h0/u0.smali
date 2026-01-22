.class public final synthetic Lh0/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lh0/w0;

.field public final synthetic f:Lh0/o0;

.field public final synthetic g:Ljava/util/Map$Entry;


# direct methods
.method public synthetic constructor <init>(Lh0/w0;Lh0/o0;Ljava/util/Map$Entry;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/u0;->e:Lh0/w0;

    iput-object p2, p0, Lh0/u0;->f:Lh0/o0;

    iput-object p3, p0, Lh0/u0;->g:Ljava/util/Map$Entry;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lh0/u0;->e:Lh0/w0;

    iget-object v1, p0, Lh0/u0;->f:Lh0/o0;

    iget-object v2, p0, Lh0/u0;->g:Ljava/util/Map$Entry;

    invoke-static {v0, v1, v2}, Lh0/w0;->b(Lh0/w0;Lh0/o0;Ljava/util/Map$Entry;)V

    return-void
.end method
