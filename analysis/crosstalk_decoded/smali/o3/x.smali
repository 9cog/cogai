.class final Lo3/x;
.super Lo3/h1;
.source "SourceFile"


# instance fields
.field final synthetic f:Lw3/m;


# direct methods
.method constructor <init>(Lw3/m;)V
    .locals 0

    iput-object p1, p0, Lo3/x;->f:Lw3/m;

    invoke-direct {p0}, Lo3/h1;-><init>()V

    return-void
.end method


# virtual methods
.method public final G(Lcom/google/android/gms/common/api/Status;Landroid/location/Location;)V
    .locals 1

    iget-object v0, p0, Lo3/x;->f:Lw3/m;

    invoke-static {p1, p2, v0}, La3/k;->a(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;Lw3/m;)V

    return-void
.end method
