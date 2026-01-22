.class public final synthetic Lq3/sh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/g;


# instance fields
.field public final synthetic a:Lq3/th;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Lq3/th;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq3/sh;->a:Lq3/th;

    iput-wide p2, p0, Lq3/sh;->b:J

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Exception;)V
    .locals 3

    iget-object v0, p0, Lq3/sh;->a:Lq3/th;

    iget-wide v1, p0, Lq3/sh;->b:J

    invoke-virtual {v0, v1, v2, p1}, Lq3/th;->b(JLjava/lang/Exception;)V

    return-void
.end method
