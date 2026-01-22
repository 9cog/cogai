.class public final synthetic Lr2/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt2/b$a;


# instance fields
.field public final synthetic a:Lr2/r;

.field public final synthetic b:Lk2/o;


# direct methods
.method public synthetic constructor <init>(Lr2/r;Lk2/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/l;->a:Lr2/r;

    iput-object p2, p0, Lr2/l;->b:Lk2/o;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lr2/l;->a:Lr2/r;

    iget-object v1, p0, Lr2/l;->b:Lk2/o;

    invoke-static {v0, v1}, Lr2/r;->d(Lr2/r;Lk2/o;)Ljava/lang/Iterable;

    move-result-object v0

    return-object v0
.end method
