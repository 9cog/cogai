.class public abstract Lp8/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public e:J

.field public f:Lp8/i;


# direct methods
.method public constructor <init>()V
    .locals 3

    sget-object v0, Lp8/l;->g:Lp8/i;

    const-wide/16 v1, 0x0

    invoke-direct {p0, v1, v2, v0}, Lp8/h;-><init>(JLp8/i;)V

    return-void
.end method

.method public constructor <init>(JLp8/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lp8/h;->e:J

    iput-object p3, p0, Lp8/h;->f:Lp8/i;

    return-void
.end method
