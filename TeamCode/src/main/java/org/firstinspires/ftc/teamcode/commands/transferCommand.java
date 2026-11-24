package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.depositMechanism;
import org.firstinspires.ftc.teamcode.subsystems.transferMechanism;

public class transferCommand {
    //commands for deposit mechanism
    transferMechanism transfer;

    HardwareMap hmap;
    Telemetry localTelemetry;
    public transferCommand(HardwareMap hardwareMap, Telemetry telemetry)
    {
        this.hmap = hardwareMap;
        this.localTelemetry = telemetry;
        this.transfer = new transferMechanism(hardwareMap, telemetry);
    }

    /**
     * starts sending pollen/nectar to deposit
     * @return
     */
    public Command startShoot(){
        return Command.build()
                .setStart(()->{
                    transfer.start();

                })
                .setExecute(()->{transfer.start();})
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }

    /**
     * stops sending pollen/nectar to deposit
     * @return
     */
    public Command endShoot() {
        return Command.build()
                .setStart(() -> {
                    transfer.endShoot();
                })
                .setDone(()->{
                    return true;
                })
                .setEnd(endCondition->{})
                .requiring();
    }


}

