.class public final Lv5/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lx5/i;

.field private final b:Lp3/o0;


# direct methods
.method public constructor <init>(Lx5/i;)V
    .locals 1

    const-string v0, "common"

    invoke-static {v0}, Lp3/w0;->b(Ljava/lang/String;)Lp3/o0;

    move-result-object v0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv5/a;->a:Lx5/i;

    iput-object v0, p0, Lv5/a;->b:Lp3/o0;

    return-void
.end method
